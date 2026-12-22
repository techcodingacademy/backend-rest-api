package dev.techcodingacedemy.services
import dev.techcodingacedemy.datasources.NoteRepository
import dev.techcodingacedemy.model.Note
import org.springframework.stereotype.Service

@Service
class NoteServices(
    private val noteRepository: NoteRepository
) {
    fun getNotes(): List<Note> = noteRepository.getNotes()

    fun createNotes():
}