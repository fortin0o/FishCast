package com.donald.fishcast.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.donald.fishcast.domain.model.LocationInfo
import com.donald.fishcast.domain.model.MarineInfo
import com.donald.fishcast.domain.model.WeatherInfo
import com.donald.fishcast.domain.repository.WeatherRepository
import com.donald.fishcast.domain.usecase.CalculateFishingScoreUseCase
import com.donald.fishcast.domain.model.FishingScore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class WeatherDetailUiState(
    val isLoading: Boolean = true,
    val selectedLocation: LocationInfo = LocationInfo.DEFAULT_LOCATIONS.first(),
    val weather: WeatherInfo? = null,
    val marine: MarineInfo? = null,
    val fishingScore: FishingScore? = null
)

class WeatherDetailViewModel(
    private val weatherRepository: WeatherRepository,
    private val calculateFishingScoreUseCase: CalculateFishingScoreUseCase = CalculateFishingScoreUseCase()
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherDetailUiState())
    val uiState: StateFlow<WeatherDetailUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun setLocation(location: LocationInfo) {
        _uiState.value = _uiState.value.copy(selectedLocation = location)
        loadData()
    }

    fun refresh() {
        loadData()
    }

    private fun loadData() {
        val location = _uiState.value.selectedLocation
        _uiState.value = _uiState.value.copy(isLoading = true)

        viewModelScope.launch {
            val weatherResult = weatherRepository.getWeatherInfo(location.latitude, location.longitude)
            val marineResult = weatherRepository.getMarineInfo(location.latitude, location.longitude)

            val weather = weatherResult.data ?: WeatherInfo(28.5, 1, 12.0, 120, 75)
            val marine = marineResult.data ?: MarineInfo(0.6, 28.0, 5.5, 135)
            val score = calculateFishingScoreUseCase(weather, marine)

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                weather = weather,
                marine = marine,
                fishingScore = score
            )
        }
    }
}
