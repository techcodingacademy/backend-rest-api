package dev.techcodingacedemy.datasources

import dev.techcodingacedemy.model.Note
import org.springframework.stereotype.Repository

@Repository
class NoteRepository {
    // Here we need fake database to retrieved data from
    val mockDataBaseForNote = mutableListOf<Note>(
        Note(
            title = "Learn Spring Boot",

            content = "Study controllers, services, repositories and dependency injection.",

            category = "Education",

            color = "#FFF9C4",

            isPinned = true,
            isArchived = false
        ),

        Note(

            title = "Shopping List",

            content = "Buy rice, eggs, milk, bread and vegetables.",

            category = "Personal",

            color = "#C8E6C9",
            isArchived = false,
            isPinned = true
        ),

        Note(

            title = "Android Interview Preparation",

            content = "Review Kotlin, Coroutines, Flow, MVVM and Jetpack Compose.",

            category = "Career",

            color = "#BBDEFB",

            isPinned = true,
            isArchived = false

        ),

        Note(
            title = "Backend Project",

            content = "Build a shopping mall REST API using Spring Boot and PostgreSQL.",

            category = "Project",

            color = "#E1BEE7",
            isArchived = false,
            isPinned = true

        ),

        Note(

            title = "Monthly Budget",

            content = "Review income, expenses, savings and monthly bills.",

            category = "Finance",

            color = "#FFCCBC",
            isPinned = true,
            isArchived = false

        ),

        Note(
            title = "Database Practice",

            content = "Practice SQL joins, indexing, transactions and relationships.",

            category = "Education",

            color = "#FFF9C4",
            isArchived = true,
            isPinned = false

        ),

        Note(

            title = "Exercise Routine",

            content = "Walk for 30 minutes and exercise three times weekly.",

            category = "Health",

            color = "#C8E6C9",
            isPinned = true,
            isArchived = false

        ),

        Note(

            title = "Old Project Ideas",

            content = "Review previous mobile application ideas.",

            category = "Project",

            color = "#E1BEE7",

            isArchived = true,
            isPinned = false
        ),

        Note(
            title = "REST API Security",

            content = "Learn Spring Security, JWT and role-based authorization.",

            category = "Education",

            color = "#FFF9C4",

            isPinned = true,
            isArchived = false

        ),

        Note(

            title = "Weekly Goals",

            content = "Complete assignments and practice backend development.",

            category = "Personal",

            color = "#BBDEFB",
            isPinned = false,
            isArchived = true


        )
    )

    //We need to define function or have behaviour that when called trigger and retrieved data.
    fun getNotes() = mockDataBaseForNote

    fun getNoteById(id: String): Note? {
        return mockDataBaseForNote.find { note -> note.id == id }
    }

    fun createNote(note: Note): Note {
        mockDataBaseForNote.add(note)
        return note
    }

    fun deleteNoteById(id: String): Boolean {
        return mockDataBaseForNote.removeIf { note -> note.id == id }
    }

    fun updateNoteById(id: String, note: Note): Note? {
        val index = mockDataBaseForNote.indexOfFirst { note -> note.id == id }
        if (index == -1) {
            return null
        }
        val updatedNote = note.copy(id = id)
        mockDataBaseForNote[index] = updatedNote
        return updatedNote
    }
}