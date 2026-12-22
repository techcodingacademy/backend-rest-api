package dev.techcodingacedemy.model
import java.util.UUID

data class Note(
    val id: String = UUID.randomUUID().toString(),
    val title:String,
    val content:String,
    val category: String,
    val color: String,
    val isPinned: Boolean,
    val isArchived: Boolean
)
