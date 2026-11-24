package com.donald.fishcast.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.donald.fishcast.domain.model.Fish
import com.donald.fishcast.domain.repository.FishRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class FishEncyclopediaUiState(
    val isLoading: Boolean = true,
    val allFish: List<Fish> = emptyList(),
    val filteredFish: List<Fish> = emptyList(),
    val searchQuery: String = ""
)

class FishEncyclopediaViewModel(
    private val fishRepository: FishRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(FishEncyclopediaUiState())
    val uiState: StateFlow<FishEncyclopediaUiState> = _uiState.asStateFlow()

    init {
        loadFish()
    }

    fun onSearchQueryChanged(query: String, isIndonesian: Boolean = false) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
        filterFish(query, isIndonesian)
    }

    private fun filterFish(query: String, isIndonesian: Boolean) {
        val all = _uiState.value.allFish
        if (query.isBlank()) {
            _uiState.value = _uiState.value.copy(filteredFish = all)
        } else {
            val lower = query.lowercase().trim()
            val filtered = all.filter { fish ->
                fish.nameId.lowercase().contains(lower) ||
                        fish.nameEn.lowercase().contains(lower) ||
                        fish.scientificName.lowercase().contains(lower) ||
                        fish.habitatId.lowercase().contains(lower) ||
                        fish.habitatEn.lowercase().contains(lower) ||
                        fish.commonLocationsId.any { it.lowercase().contains(lower) } ||
                        fish.commonLocationsEn.any { it.lowercase().contains(lower) }
            }
            _uiState.value = _uiState.value.copy(filteredFish = filtered)
        }
    }

    private fun loadFish() {
        viewModelScope.launch {
            val list = fishRepository.getAllFish()
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                allFish = list,
                filteredFish = list
            )
        }
    }
}
