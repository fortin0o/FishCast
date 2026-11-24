package com.donald.fishcast.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.donald.fishcast.domain.model.Fish
import com.donald.fishcast.domain.repository.FishRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class FishDetailUiState(
    val isLoading: Boolean = true,
    val fish: Fish? = null
)

class FishDetailViewModel(
    private val fishRepository: FishRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(FishDetailUiState())
    val uiState: StateFlow<FishDetailUiState> = _uiState.asStateFlow()

    fun loadFish(fishId: String) {
        if (_uiState.value.fish?.id == fishId && !_uiState.value.isLoading) return
        viewModelScope.launch {
            if (_uiState.value.fish?.id != fishId) {
                _uiState.value = _uiState.value.copy(isLoading = true)
            }
            val fish = fishRepository.getFishById(fishId)
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                fish = fish
            )
        }
    }
}
