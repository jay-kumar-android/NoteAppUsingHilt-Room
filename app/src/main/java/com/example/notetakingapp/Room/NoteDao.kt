package com.example.notetakingapp.Room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Insert
    suspend fun insert(note: Note)

    @Query("SELECT*FROM notes ORDER BY timestamp DESC")
    fun getAllNote(): Flow<List<Note>>

}

