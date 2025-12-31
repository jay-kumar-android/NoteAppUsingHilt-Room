package com.example.notetakingapp.repo

import com.example.notetakingapp.Room.Note
import com.example.notetakingapp.Room.NoteDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NoteRepository @Inject constructor(private val noteDao: NoteDao) {

    suspend fun insertNote(note: Note){
        noteDao.insert(note)
    }

    val allNotesInDB: Flow<List<Note>> = noteDao.getAllNote()

}