package com.zainab.library.route

import com.zainab.library.dto.HealthDto
import com.zainab.library.dto.HealthStatus
import com.zainab.library.service.HealthCheck
import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get

fun Route.healthRoute(healthCheck: HealthCheck) {
    get("/health") {
        val status = healthCheck.check()
        val httpStatus =
            when (status) {
                HealthStatus.UP -> HttpStatusCode.OK
                HealthStatus.DOWN -> HttpStatusCode.ServiceUnavailable
            }
        call.respond(httpStatus, HealthDto(status))
    }
}
