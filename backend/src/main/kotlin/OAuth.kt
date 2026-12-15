package com.zenmo.backend

import org.http4k.client.JavaHttpClient
import org.http4k.core.Credentials
import org.http4k.core.Filter
import org.http4k.core.Method
import org.http4k.core.Request
import org.http4k.core.Response
import org.http4k.core.Status.Companion.OK
import org.http4k.core.Status.Companion.SEE_OTHER
import org.http4k.core.Uri
import org.http4k.core.query
import org.http4k.core.then
import org.http4k.routing.RoutingHttpHandler
import org.http4k.routing.bind
import org.http4k.routing.routes
import org.http4k.security.OAuthProvider
import org.http4k.security.OAuthProviderConfig


fun OAuthHandler(
    baseUrl: String,
    clientId: String,
    clientSecret: String,
    orchestratorClientId: String,
    persistence: InMemorySessionOAuthPersistence,
): RoutingHttpHandler {
    // the callback uri which is configured in our OAuth provider
    val callbackUri = Uri.of("$baseUrl/oauth/callback")

    val keycloakBase = "https://keycloak.zenmo.com/realms/zenmo/protocol/openid-connect"
    val keycloakTokenPath = "/token"

    // custom OAuth2 provider configuration
    val oauthProvider = OAuthProvider(
        OAuthProviderConfig(
            authBase = Uri.of(keycloakBase),
            authPath = "/auth",
            tokenPath = keycloakTokenPath,
            credentials = Credentials(clientId, clientSecret),
        ),
        JavaHttpClient(),
        callbackUri,
        listOf("profile", "email", "openid"),
        persistence,
    )

    val userInfoController = UserInfoController(persistence::retrieveIdToken)
    val orchestratorTokenController = OrchestratorTokenController(
        accessTokenProvider = persistence::retrieveToken,
        keycloakClient = JavaHttpClient(),
        tokenUrl = keycloakBase + keycloakTokenPath,
        clientId = clientId,
        clientSecret = clientSecret,
        orchestratorClientId = orchestratorClientId,
    )

    return routes(
        callbackUri.path bind Method.GET to RestartExpiredLogin(persistence::retrieveOriginalUri).then(oauthProvider.callback),
        "/login" bind Method.GET to oauthProvider.authFilter.then {
            val redirectTo = it.query("redirect_to")
            if (redirectTo != null) {
                Response(SEE_OTHER).header("Location", redirectTo)
            } else {
                Response(OK).body("logged in")
            }
        },
        "/logout" bind Method.GET to { request ->
            persistence.clearSession(request)
            Response(OK).body("logged out")
        },
        "/user-info".bind(Method.GET) to userInfoController::handler,
        "/orchestrator-token".bind(Method.GET) to orchestratorTokenController::handler,
    )
}

/**
 * Keycloak sends the user back with error_description=authentication_expired
 * when the login page was open too long, or the user already logged in from another tab.
 * Instead of failing, start a new login to the page the user came from.
 * Keycloak usually still has a session, so the user doesn't see the login form again.
 */
fun RestartExpiredLogin(retrieveOriginalUri: (Request) -> Uri?) = Filter { next ->
    { request ->
        if (request.query("error_description") == "authentication_expired") {
            val login = Uri.of("/login")
            val location = retrieveOriginalUri(request)
                ?.let { login.query("redirect_to", it.toString()) }
                ?: login
            Response(SEE_OTHER).header("Location", location.toString())
        } else {
            next(request)
        }
    }
}
