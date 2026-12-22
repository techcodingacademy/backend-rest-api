package dev.techcodingacedemy.services
import dev.techcodingacedemy.datasources.NoteRepository
import dev.techcodingacedemy.model.Note
import org.springframework.stereotype.Service

@Service
class NoteServices(
    private val noteRepository: NoteRepository
) {
    fun getNotes(): List<Note> = noteRepository.getNotes()

    fun createNotes(note: Note): Note {
       return noteRepository.createNote(note)
    }

    fun findNoteById(id: String): Note? {
        return  noteRepository.getNoteById(id)
    }

    fun deleteNote(id: String): Boolean {
        return noteRepository.deleteNoteById(id)
    }

    fun updateNoteById(id: String,note: Note): Note? {
        return noteRepository.updateNoteById(id,note)
    }
}