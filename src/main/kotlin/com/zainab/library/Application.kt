package com.zainab.library

import com.zainab.library.config.ConfigurationProvider
import com.zainab.library.config.configureCallLogging
import com.zainab.library.config.configureDatabase
import com.zainab.library.config.configureFlowId
import com.zainab.library.config.configureRouting
import com.zainab.library.config.configureSerialization
import com.zainab.library.service.DatabaseHealthCheck
import com.zainab.library.service.HealthCheck
import io.github.oshai.kotlinlogging.KotlinLogging
import io.ktor.server.application.Application
import io.ktor.server.netty.EngineMain

private val logger = KotlinLogging.logger {}

fun main(args: Array<String>) = EngineMain.main(args)

fun Application.module() {
    val appConfig = ConfigurationProvider.load(environment.config)
    logger.info { "Starting ${appConfig.name}" }

    val database = configureDatabase(appConfig.database)
    val healthCheck = DatabaseHealthCheck(database)
    configureApp(healthCheck)
}

fun Application.configureApp(healthCheck: HealthCheck) {
    configureFlowId()
    configureCallLogging()
    configureSerialization()
    configureRouting(healthCheck)
}
