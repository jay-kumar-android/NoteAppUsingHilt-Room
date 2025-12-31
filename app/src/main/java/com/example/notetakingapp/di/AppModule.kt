package com.example.notetakingapp.di

import android.content.Context
import com.example.notetakingapp.Room.NoteDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    @Provides
    @Singleton
    fun ProvideNoteDatabase(@ApplicationContext context: Context): NoteDatabase{
        return NoteDatabase.getDatabase(context)
    }

    @Provides
    @Singleton
    fun ProvideNoteDao(noteDatabase: NoteDatabase) = noteDatabase.notDao()








}