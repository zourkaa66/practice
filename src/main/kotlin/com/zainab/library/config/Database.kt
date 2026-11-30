package com.zainab.library.config

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import io.github.oshai.kotlinlogging.KotlinLogging
import io.ktor.server.application.Application
import io.ktor.server.application.ApplicationStopped
import org.flywaydb.core.Flyway
import org.jetbrains.exposed.sql.Database
import javax.sql.DataSource

private val logger = KotlinLogging.logger {}
private const val MIGRATIONS_LOCATION = "classpath:db/migration"

fun Application.configureDatabase(config: DatabaseConfig): Database {
    val dataSource = createDataSource(config)
    runMigrations(dataSource)
    monitor.subscribe(ApplicationStopped) { dataSource.close() }
    return Database.connect(dataSource)
}

private fun createDataSource(config: DatabaseConfig): HikariDataSource =
    HikariDataSource(
        HikariConfig().apply {
            jdbcUrl = config.url
            username = config.user
            password = config.password
            maximumPoolSize = config.maxPoolSize
            connectionTimeout = config.connectionTimeoutMs
        },
    )

private fun runMigrations(dataSource: DataSource) {
    val result =
        Flyway
            .configure()
            .dataSource(dataSource)
            .locations(MIGRATIONS_LOCATION)
            .load()
            .migrate()
    logger.info { "Flyway applied ${result.migrationsExecuted} migration(s)" }
}
