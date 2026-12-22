package dev.techcodingacedemy.controllers
import dev.techcodingacedemy.model.Note
import dev.techcodingacedemy.services.NoteServices
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/notes")
class NoteControllers(
    private val noteServices: NoteServices
) {
   //Apply CRUD ACTION
    @GetMapping
    fun getListOfNotes(): List<Note>{
        return noteServices.getNotes()
    }

    @PostMapping
    fun createNote(
        @RequestBody note: Note
    ): Note?{
      return noteServices.createNotes(note)
    }


}