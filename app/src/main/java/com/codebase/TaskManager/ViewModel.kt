package com.codebase.TaskManager



import android.app.Application
import androidx.lifecycle.*
import com.codebase.TaskManager.database.Note
import com.codebase.TaskManager.database.NoteDatabase
import com.codebase.TaskManager.database.NoteRepository
import kotlinx.coroutines.launch

class NoteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NoteRepository
    val allNotes: LiveData<List<Note>>

    init {
        val dao = NoteDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(dao)
        allNotes = repository.allNotes.asLiveData()
    }

    fun insert(note: Note) = viewModelScope.launch {
        repository.insert(note)
    }

    fun delete(note: Note) = viewModelScope.launch {
        repository.delete(note)
    }

    suspend fun getNoteById(id: Int) = repository.getNoteById(id)
}