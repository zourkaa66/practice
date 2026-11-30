package com.zainab.library.table

import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.javatime.timestampWithTimeZone

private const val ISBN_LENGTH = 13

object BooksTable : Table("books") {
    val bookId = uuid("book_id")
    val isbn = varchar("isbn", ISBN_LENGTH)
    val title = text("title")
    val author = text("author")
    val totalCopies = integer("total_copies")
    val createdAt = timestampWithTimeZone("created_at")
    val updatedAt = timestampWithTimeZone("updated_at")

    override val primaryKey = PrimaryKey(bookId)
}
