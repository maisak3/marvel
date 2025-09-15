package com.example.marvel.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.marvel.data.model.Character
import com.example.marvel.data.repository.CharacterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ResourceItem(
    val name: String,
    val resourceURI: String,
    var imageUrl: String? = null, // Lazy-loaded
    var isImageLoading: Boolean = false
)

data class ModalState(
    val items: List<ResourceItem> = emptyList(),
    val currentIndex: Int = 0,
    val isVisible: Boolean = false
)

data class CharacterDetailUiState(
    val name: String = "",
    val description: String = "",
    val thumbnail: String? = null,
    val headerImage: String? = null,
    val links: List<com.example.marvel.data.model.UrlRef> = emptyList(),
    val comics: List<ResourceItem> = emptyList(),
    val series: List<ResourceItem> = emptyList(),
    val stories: List<ResourceItem> = emptyList(),
    val events: List<ResourceItem> = emptyList(),
    val modalState: ModalState = ModalState(),
    val error: String? = null,
    val loading: Boolean = false
)

@HiltViewModel
class CharacterDetailViewModel @Inject constructor(
    private val repo: CharacterRepository
) : ViewModel() {

    private val _ui = MutableStateFlow(CharacterDetailUiState())
    val uiState: StateFlow<CharacterDetailUiState> = _ui

    fun loadCharacter(id: Int) {
        viewModelScope.launch {
            _ui.value = _ui.value.copy(loading = true, error = null)
            try {
                val response = repo.characterById(id)
                val details: Character = response.data.results.firstOrNull() 
                    ?: throw Exception("Character not found")

                // Set basic info immediately (fast)
                _ui.value = _ui.value.copy(
                    name = details.name,
                    description = details.description?.takeIf { it.isNotBlank() } 
                        ?: "No description available.",
                    thumbnail = details.thumbnail?.url("portrait_uncanny"),
                    headerImage = details.thumbnail?.url("landscape_incredible"),
                    links = details.urls.orEmpty(),
                    // Create resource items WITHOUT images (lazy-load later)
                    comics = details.comics?.items?.map { 
                        ResourceItem(it.name, it.resourceURI) 
                    }.orEmpty(),
                    series = details.series?.items?.map { 
                        ResourceItem(it.name, it.resourceURI) 
                    }.orEmpty(),
                    stories = details.stories?.items?.map { 
                        ResourceItem(it.name, it.resourceURI) 
                    }.orEmpty(),
                    events = details.events?.items?.map { 
                        ResourceItem(it.name, it.resourceURI) 
                    }.orEmpty(),
                    loading = false
                )
            } catch (e: Exception) {
                _ui.value = _ui.value.copy(
                    error = e.message ?: "Unknown error",
                    loading = false
                )
            }
        }
    }

    // Lazy-load image for a specific item when needed
    fun loadImageForItem(resourceURI: String, category: String) {
        viewModelScope.launch {
            try {
                val response = repo.fetchByResourceUrl(resourceURI)
                val thumbnailMap = response["thumbnail"] as? Map<String, Any?>
                val imageUrl = if (thumbnailMap != null) {
                    val path = thumbnailMap["path"] as? String
                    val extension = thumbnailMap["extension"] as? String
                    if (path != null && extension != null) {
                        "${path.replace("http://", "https://")}/portrait_xlarge.$extension"
                    } else null
                } else null

                // Update the specific item with the loaded image
                updateItemImage(resourceURI, category, imageUrl)
            } catch (e: Exception) {
                // If image loading fails, keep the item without image
                updateItemImage(resourceURI, category, null)
            }
        }
    }

    private fun updateItemImage(resourceURI: String, category: String, imageUrl: String?) {
        val currentState = _ui.value
        val updatedState = when (category) {
            "comics" -> currentState.copy(
                comics = currentState.comics.map { item ->
                    if (item.resourceURI == resourceURI) {
                        item.copy(imageUrl = imageUrl, isImageLoading = false)
                    } else item
                }
            )
            "series" -> currentState.copy(
                series = currentState.series.map { item ->
                    if (item.resourceURI == resourceURI) {
                        item.copy(imageUrl = imageUrl, isImageLoading = false)
                    } else item
                }
            )
            "stories" -> currentState.copy(
                stories = currentState.stories.map { item ->
                    if (item.resourceURI == resourceURI) {
                        item.copy(imageUrl = imageUrl, isImageLoading = false)
                    } else item
                }
            )
            "events" -> currentState.copy(
                events = currentState.events.map { item ->
                    if (item.resourceURI == resourceURI) {
                        item.copy(imageUrl = imageUrl, isImageLoading = false)
                    } else item
                }
            )
            else -> currentState
        }
        _ui.value = updatedState
    }

    fun openModal(items: List<ResourceItem>, startIndex: Int) {
        _ui.value = _ui.value.copy(
            modalState = ModalState(
                items = items,
                currentIndex = startIndex,
                isVisible = true
            )
        )
    }

    fun closeModal() {
        _ui.value = _ui.value.copy(
            modalState = _ui.value.modalState.copy(isVisible = false)
        )
    }

    fun nextItem() {
        val current = _ui.value.modalState
        if (current.currentIndex < current.items.size - 1) {
            _ui.value = _ui.value.copy(
                modalState = current.copy(currentIndex = current.currentIndex + 1)
            )
        }
    }

    fun previousItem() {
        val current = _ui.value.modalState
        if (current.currentIndex > 0) {
            _ui.value = _ui.value.copy(
                modalState = current.copy(currentIndex = current.currentIndex - 1)
            )
        }
    }

    fun openUrl(url: String) {
        // This will be handled in the UI layer
    }
}
