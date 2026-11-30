package com.zainab.library.model

import java.time.OffsetDateTime
import java.util.UUID

data class Book(
    val id: UUID,
    val title: String,
    val author: String,
    val totalCopies: Int,
    val isbn: String,
    val createdAt: OffsetDateTime,
    val updatedAt: OffsetDateTime,
)
