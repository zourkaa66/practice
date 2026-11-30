package com.zainab.library.route

import com.zainab.library.configureApp
import com.zainab.library.dto.HealthStatus
import com.zainab.library.service.HealthCheck
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.server.testing.testApplication
import io.mockk.coEvery
import io.mockk.mockk
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@DisplayName("HealthRoute")
class HealthRouteTest {
    private val healthCheck = mockk<HealthCheck>()

    @Nested
    @DisplayName("when GET /health is called")
    inner class GetHealth {
        @Test
        fun `should return 200 and status UP when database is up`() =
            testApplication {
                coEvery { healthCheck.check() } returns HealthStatus.UP
                application { configureApp(healthCheck) }

                val response = client.get("/health")

                assertEquals(HttpStatusCode.OK, response.status)
                assertEquals(ContentType.Application.Json, response.contentType()?.withoutParameters())
                assertEquals("""{"status":"UP"}""", response.bodyAsText())
            }

        @Test
        fun `should return 503 and status DOWN when database is down`() =
            testApplication {
                coEvery { healthCheck.check() } returns HealthStatus.DOWN
                application { configureApp(healthCheck) }

                val response = client.get("/health")

                assertEquals(HttpStatusCode.ServiceUnavailable, response.status)
                assertEquals("""{"status":"DOWN"}""", response.bodyAsText())
            }
    }
}