package dev.techcodingacedemy.controllers

import dev.techcodingacedemy.model.Note
import dev.techcodingacedemy.services.NoteServices
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/notes")
class NoteControllers(
    private val noteServices: NoteServices
) {

    // READ ALL NOTES
    @GetMapping
    fun getListOfNotes(): List<Note> {
        return noteServices.getNotes()
    }

    // CREATE NOTE
    @PostMapping
    fun createNote(
        @RequestBody note: Note
    ): Note {
        return noteServices.createNotes(note)
    }

    // READ NOTE BY ID
    @GetMapping("/{id}")
    fun findNoteById(
        @PathVariable id: String
    ): Note? {
        return noteServices.findNoteById(id)
    }

    // UPDATE NOTE BY ID
    @PutMapping("/{id}")
    fun updateNoteById(
        @PathVariable id: String,
        @RequestBody note: Note
    ): Note? {
        return noteServices.updateNoteById(id, note)
    }

    // DELETE NOTE BY ID
    @DeleteMapping("/{id}")
    fun deleteNoteById(
        @PathVariable id: String
    ): Boolean {
        return noteServices.deleteNote(id)
    }
}