package com.example.data.source.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.data.dao.NoteDao
import com.example.data.model.NoteEntity

@Database(entities = [NoteEntity::class], version = 1)
abstract class NoteDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}