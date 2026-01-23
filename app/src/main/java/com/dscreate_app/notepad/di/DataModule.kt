package com.dscreate_app.notepad.di

import android.content.Context
import com.dscreate_app.notepad.data.database.NotepadDao
import com.dscreate_app.notepad.data.database.NotepadDatabase
import com.dscreate_app.notepad.data.database.NotepadRepositoryImpl
import com.dscreate_app.notepad.domain.repository.INotepadRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface DataModule {

    @Singleton
    @Binds
    fun bindRepository(
        impl: NotepadRepositoryImpl
    ): INotepadRepository

    companion object {

        @Singleton
        @Provides
        fun provideNotepadDatabase(
            @ApplicationContext context: Context
        ): NotepadDatabase {
            return NotepadDatabase.getInstance(context)
        }

        @Singleton
        @Provides
        fun NotepadDao(
            database: NotepadDatabase
        ): NotepadDao {
            return database.notepadDao()
        }
    }
}