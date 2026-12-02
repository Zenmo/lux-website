package com.zenmo.backend

import org.http4k.core.Method.GET
import org.http4k.core.Request
import org.http4k.core.Response
import org.http4k.core.Status.Companion.BAD_GATEWAY
import org.http4k.core.Status.Companion.BAD_REQUEST
import org.http4k.core.Status.Companion.OK
import org.http4k.core.Status.Companion.SERVICE_UNAVAILABLE
import org.http4k.core.body.form
import org.http4k.security.AccessToken
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class OrchestratorTokenControllerTest {
    private fun controller(
        accessToken: AccessToken?,
        keycloakResponse: Response,
        onKeycloakRequest: (Request) -> Unit = {},
    ) = OrchestratorTokenController(
        accessTokenProvider = { accessToken },
        keycloakClient = { request ->
            onKeycloakRequest(request)
            keycloakResponse
        },
        tokenUrl = "https://keycloak.example/token",
        clientId = "website",
        clientSecret = "website-secret",
        orchestratorClientId = "orchestrator",
    )

    @Test
    fun exchangesTheUserTokenForAnOrchestratorToken() {
        var keycloakRequest: Request? = null
        val response = controller(
            accessToken = AccessToken("user-token"),
            keycloakResponse = Response(OK).body("""{"access_token":"orchestrator-token","expires_in":300,"token_type":"Bearer"}"""),
            onKeycloakRequest = { keycloakRequest = it },
        ).handler(Request(GET, "/orchestrator-token"))

        assertEquals(OK, response.status)
        assertEquals("""{"accessToken":"orchestrator-token"}""", response.bodyString())

        val sentRequest = keycloakRequest!!
        assertEquals("application/x-www-form-urlencoded", sentRequest.header("Content-Type")?.substringBefore(";"))
        assertEquals("urn:ietf:params:oauth:grant-type:token-exchange", sentRequest.form("grant_type"))
        assertEquals("user-token", sentRequest.form("subject_token"))
        assertEquals("orchestrator", sentRequest.form("audience"))
        assertEquals("lux-orchestrator-audience", sentRequest.form("scope"))
        assertEquals("website", sentRequest.form("client_id"))
        assertEquals("website-secret", sentRequest.form("client_secret"))
    }

    @Test
    fun returnsUnauthorizedWithoutLogin() {
        var keycloakRequest: Request? = null
        val response = controller(
            accessToken = null,
            keycloakResponse = Response(OK),
            onKeycloakRequest = { keycloakRequest = it },
        ).handler(Request(GET, "/orchestrator-token"))

        assertEquals(401, response.status.code)
        assertNull(keycloakRequest)
    }

    @Test
    fun returnsUnauthorizedWhenKeycloakRefuses() {
        val response = controller(
            accessToken = AccessToken("user-token"),
            keycloakResponse = Response(BAD_REQUEST).body("""{"error":"invalid_request"}"""),
        ).handler(Request(GET, "/orchestrator-token"))

        assertEquals(401, response.status.code)
    }

    @Test
    fun returnsBadGatewayWhenKeycloakFails() {
        val response = controller(
            accessToken = AccessToken("user-token"),
            keycloakResponse = Response(SERVICE_UNAVAILABLE),
        ).handler(Request(GET, "/orchestrator-token"))

        assertEquals(BAD_GATEWAY, response.status)
    }
}
