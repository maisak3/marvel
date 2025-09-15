package com.example.marvel.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.marvel.data.model.Character
import com.example.marvel.data.repository.CharacterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class CharacterListViewModel @Inject constructor(
    private val repo: CharacterRepository
) : ViewModel() {

    private val query = MutableStateFlow<String?>(null)

    val characters: Flow<PagingData<Character>> =
        query.debounce(300).distinctUntilChanged()
            .flatMapLatest { repo.pager(it).flow }
            .cachedIn(viewModelScope)

    fun search(text: String?) {
        query.value = text?.takeIf { it.isNotBlank() } // Fix: ensure null when blank
    }
}
