package com.zainab.library.config

import com.zainab.library.route.healthRoute
import com.zainab.library.service.HealthCheck
import io.ktor.server.application.Application
import io.ktor.server.routing.routing

fun Application.configureRouting(healthCheck: HealthCheck) {
    routing {
        healthRoute(healthCheck)
    }
}
