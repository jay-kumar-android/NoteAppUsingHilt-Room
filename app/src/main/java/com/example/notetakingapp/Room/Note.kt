package com.example.notetakingapp.Room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("notes")
data class Note(
    @PrimaryKey(true)
    val id: Int =0,
    val title: String,
    val content:String,
    val timestamp: Long
    )
