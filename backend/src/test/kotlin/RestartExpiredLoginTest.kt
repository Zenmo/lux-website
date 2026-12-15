package com.zenmo.backend

import org.http4k.core.Method.GET
import org.http4k.core.Request
import org.http4k.core.Response
import org.http4k.core.Status.Companion.FORBIDDEN
import org.http4k.core.Status.Companion.SEE_OTHER
import org.http4k.core.Uri
import org.http4k.core.query
import org.http4k.core.then
import kotlin.test.Test
import kotlin.test.assertEquals

class RestartExpiredLoginTest {
    private val callback = { _: Request -> Response(FORBIDDEN) }

    private val expired = Request(GET, "/oauth/callback")
        .query("error", "temporarily_unavailable")
        .query("error_description", "authentication_expired")
        .query("state", "abc")

    @Test
    fun `restarts the login to the original page`() {
        val handler = RestartExpiredLogin { Uri.of("https://lux.energy/some-page") }.then(callback)

        val response = handler(expired)

        assertEquals(SEE_OTHER, response.status)
        assertEquals(Uri.of("/login").query("redirect_to", "https://lux.energy/some-page"), Uri.of(response.header("Location")!!))
    }

    @Test
    fun `restarts the login without an original page`() {
        val handler = RestartExpiredLogin { null }.then(callback)

        val response = handler(expired)

        assertEquals(SEE_OTHER, response.status)
        assertEquals("/login", response.header("Location"))
    }

    @Test
    fun `passes other errors to the callback`() {
        val handler = RestartExpiredLogin { null }.then(callback)

        val response = handler(Request(GET, "/oauth/callback").query("error", "access_denied"))

        assertEquals(FORBIDDEN, response.status)
    }
}
