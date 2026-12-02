package com.zenmo.backend

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.http4k.core.ContentType.Companion.APPLICATION_FORM_URLENCODED
import org.http4k.core.HttpHandler
import org.http4k.core.Method.POST
import org.http4k.core.Request
import org.http4k.core.Response
import org.http4k.core.Status.Companion.BAD_GATEWAY
import org.http4k.core.Status.Companion.OK
import org.http4k.core.Status.Companion.UNAUTHORIZED
import org.http4k.core.body.form
import org.http4k.format.KotlinxSerialization.json
import org.http4k.security.AccessToken

/**
 * Gives the browser an access token for the LUX Orchestrator,
 * so users who are logged in on this website don't have to log in to the orchestrator again.
 *
 * The user's own access token doesn't have the orchestrator as audience,
 * so exchange it at Keycloak for one that does (standard token exchange).
 */
class OrchestratorTokenController(
    private val accessTokenProvider: (Request) -> AccessToken?,
    private val keycloakClient: HttpHandler,
    private val tokenUrl: String,
    private val clientId: String,
    private val clientSecret: String,
    private val orchestratorClientId: String,
) {
    fun handler(request: Request): Response {
        val accessToken = accessTokenProvider(request)
            ?: return Response(UNAUTHORIZED).body("Not logged in")

        val keycloakResponse = keycloakClient(
            Request(POST, tokenUrl)
                // form() doesn't set the content type, and without it Keycloak ignores the body.
                .header("Content-Type", APPLICATION_FORM_URLENCODED.toHeaderValue())
                .form("grant_type", "urn:ietf:params:oauth:grant-type:token-exchange")
                .form("subject_token", accessToken.value)
                .form("subject_token_type", "urn:ietf:params:oauth:token-type:access_token")
                .form("requested_token_type", "urn:ietf:params:oauth:token-type:access_token")
                .form("audience", orchestratorClientId)
                // The optional client scope that adds the orchestrator to the token's audience.
                .form("scope", "lux-orchestrator-audience")
                .form("client_id", clientId)
                .form("client_secret", clientSecret)
        )

        if (keycloakResponse.status.clientError) {
            // Log only the error code: the description can hold details about the user.
            val error = runCatching {
                lenientJson.decodeFromString<KeycloakErrorResponse>(keycloakResponse.bodyString()).error
            }.getOrNull()
            println("Keycloak refused the token exchange for the orchestrator: ${keycloakResponse.status} $error")
            return Response(UNAUTHORIZED).body("Keycloak refused the token exchange")
        }
        if (!keycloakResponse.status.successful) {
            println("Token exchange for the orchestrator failed: ${keycloakResponse.status}")
            return Response(BAD_GATEWAY).body("Token exchange failed")
        }

        val exchangedToken = lenientJson.decodeFromString<KeycloakTokenResponse>(keycloakResponse.bodyString())
        return Response(OK).json(OrchestratorTokenResponse(exchangedToken.accessToken))
    }
}

@Serializable
private data class KeycloakTokenResponse(
    @SerialName("access_token")
    val accessToken: String,
)

@Serializable
private data class KeycloakErrorResponse(
    val error: String,
)

@Serializable
data class OrchestratorTokenResponse(
    val accessToken: String,
)

// Keycloak's token response has more fields than we need.
private val lenientJson = Json { ignoreUnknownKeys = true }
