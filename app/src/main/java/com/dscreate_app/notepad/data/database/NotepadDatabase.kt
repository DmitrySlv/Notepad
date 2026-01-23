package com.dscreate_app.notepad.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.dscreate_app.notepad.data.database.models.ContentItemDbModel
import com.dscreate_app.notepad.data.database.models.NoteDbModel

@Database(
    entities = [NoteDbModel::class, ContentItemDbModel::class],
    version = 3,
    exportSchema = false
)
abstract class NotepadDatabase : RoomDatabase() {

    companion object {
        private var instance: NotepadDatabase? = null
        private val LOCK = Any()
        private const val DB_NAME = "notepad.db"

        fun getInstance(context: Context): NotepadDatabase {
            instance?.let { return it }

            synchronized(LOCK) {
                instance?.let { return it }

                return Room.databaseBuilder(
                    context = context,
                    klass = NotepadDatabase::class.java,
                    name = DB_NAME
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { instance = it }
            }
        }
    }

    abstract fun notepadDao(): NotepadDao
}