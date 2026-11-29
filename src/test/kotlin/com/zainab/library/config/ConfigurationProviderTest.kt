package com.zainab.library.config

import io.ktor.server.config.MapApplicationConfig
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertFalse

@DisplayName("ConfigurationProvider")
class ConfigurationProviderTest {
    private val validEntries =
        mapOf(
            "app.name" to "library-service",
            "app.database.url" to "jdbc:postgresql://localhost:5432/library",
            "app.database.user" to "library",
            "app.database.password" to "secret",
            "app.database.poolSize" to "10",
            "app.database.connectionTimeoutMs" to "5000",
        )

    private fun configWith(
        overrides: Map<String, String> = emptyMap(),
        without: String? = null,
    ) = MapApplicationConfig(
        *(validEntries + overrides).filterKeys { it != without }.toList().toTypedArray(),
    )

    @Nested
    @DisplayName("when load() is invoked")
    inner class Load {
        @Test
        fun `should return AppConfig when all required keys are set`() {
            val result = ConfigurationProvider.load(configWith())

            val expected =
                AppConfig(
                    name = "library-service",
                    database =
                        DatabaseConfig(
                            url = "jdbc:postgresql://localhost:5432/library",
                            user = "library",
                            password = "secret",
                            maxPoolSize = 10,
                            connectionTimeoutMs = 5000L,
                        ),
                )
            assertEquals(expected, result)
        }

        @Test
        fun `should throw when app name is missing`() {
            val exception =
                assertThrows<IllegalArgumentException> {
                    ConfigurationProvider.load(configWith(without = "app.name"))
                }

            assertEquals("Missing required config 'app.name'", exception.message)
        }

        @Test
        fun `should throw when app name is blank`() {
            assertThrows<IllegalArgumentException> {
                ConfigurationProvider.load(configWith(mapOf("app.name" to " ")))
            }
        }

        @Test
        fun `should throw when database url is missing`() {
            val exception =
                assertThrows<IllegalArgumentException> {
                    ConfigurationProvider.load(configWith(without = "app.database.url"))
                }

            assertEquals("Missing required config 'app.database.url'", exception.message)
        }

        @Test
        fun `should throw when pool size is not an integer`() {
            val exception =
                assertThrows<IllegalArgumentException> {
                    ConfigurationProvider.load(configWith(mapOf("app.database.poolSize" to "ten")))
                }

            assertEquals("Config 'app.database.poolSize' must be a valid integer", exception.message)
        }

        @Test
        fun `should throw when timeout is not a long`() {
            val exception =
                assertThrows<IllegalArgumentException> {
                    ConfigurationProvider.load(configWith(mapOf("app.database.connectionTimeoutMs" to "soon")))
                }

            assertEquals("Config 'app.database.connectionTimeoutMs' must be a valid long", exception.message)
        }
    }

    @Nested
    @DisplayName("DatabaseConfig.toString()")
    inner class DatabaseToString {
        @Test
        fun `should not expose the password`() {
            val db = ConfigurationProvider.load(configWith()).database

            assertFalse(db.toString().contains("secret"))
        }
    }
}
