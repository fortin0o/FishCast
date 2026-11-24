package com.donald.fishcast.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.donald.fishcast.domain.model.*
import com.donald.fishcast.domain.repository.FishRepository
import com.donald.fishcast.domain.repository.WeatherRepository
import com.donald.fishcast.domain.usecase.CalculateFishingScoreUseCase
import com.donald.fishcast.utils.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

data class HomeUiState(
    val isLoading: Boolean = true,
    val selectedLocation: LocationInfo = LocationInfo.DEFAULT_LOCATIONS.first(),
    val weather: WeatherInfo? = null,
    val marine: MarineInfo? = null,
    val fishingScore: FishingScore? = null,
    val recommendedFish: List<Fish> = emptyList(),
    val spotFish: List<Fish> = emptyList(),
    val errorMessage: String? = null
)

class HomeViewModel(
    private val weatherRepository: WeatherRepository,
    private val fishRepository: FishRepository,
    private val calculateFishingScoreUseCase: CalculateFishingScoreUseCase = CalculateFishingScoreUseCase()
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _isAppReady = MutableStateFlow(false)
    val isAppReady: StateFlow<Boolean> = _isAppReady.asStateFlow()

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            withTimeoutOrNull(2500L) {
                val location = _uiState.value.selectedLocation
                val weatherResult = weatherRepository.getWeatherInfo(location.latitude, location.longitude)
                val marineResult = weatherRepository.getMarineInfo(location.latitude, location.longitude)

                val weather = weatherResult.data ?: WeatherInfo(28.5, 1, 12.0, 120, 75)
                val marine = marineResult.data ?: MarineInfo(0.6, 28.0, 5.5, 135)
                val score = calculateFishingScoreUseCase(weather, marine)
                val recommended = fishRepository.getRecommendedFish(weather, marine, location)
                val spotFishList = fishRepository.getFishForLocation(location)

                val errorMsg = if (weatherResult is Resource.Error) weatherResult.message else if (marineResult is Resource.Error) marineResult.message else null

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    weather = weather,
                    marine = marine,
                    fishingScore = score,
                    recommendedFish = recommended,
                    spotFish = spotFishList,
                    errorMessage = errorMsg
                )
            }

            // Fallback ensure state is ready even if network timed out
            if (_uiState.value.isLoading) {
                val location = _uiState.value.selectedLocation
                val weather = WeatherInfo(28.5, 1, 12.0, 120, 75)
                val marine = MarineInfo(0.6, 28.0, 5.5, 135)
                val score = calculateFishingScoreUseCase(weather, marine)
                val recommended = fishRepository.getRecommendedFish(weather, marine, location)
                val spotFishList = fishRepository.getFishForLocation(location)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    weather = weather,
                    marine = marine,
                    fishingScore = score,
                    recommendedFish = recommended,
                    spotFish = spotFishList
                )
            }
            _isAppReady.value = true
        }
    }

    fun onLocationSelected(location: LocationInfo) {
        _uiState.value = _uiState.value.copy(selectedLocation = location)
        loadData()
    }

    fun refresh() {
        loadData()
    }

    private fun loadData() {
        val location = _uiState.value.selectedLocation
        _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

        viewModelScope.launch {
            val weatherResult = weatherRepository.getWeatherInfo(location.latitude, location.longitude)
            val marineResult = weatherRepository.getMarineInfo(location.latitude, location.longitude)

            val weather = weatherResult.data ?: WeatherInfo(28.5, 0, 12.0, 120, 75)
            val marine = marineResult.data ?: MarineInfo(0.6, 28.0, 5.5, 135)
            val score = calculateFishingScoreUseCase(weather, marine)
            val recommended = fishRepository.getRecommendedFish(weather, marine, location)
            val spotFishList = fishRepository.getFishForLocation(location)

            val errorMsg = if (weatherResult is Resource.Error) weatherResult.message else if (marineResult is Resource.Error) marineResult.message else null

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                weather = weather,
                marine = marine,
                fishingScore = score,
                recommendedFish = recommended,
                spotFish = spotFishList,
                errorMessage = errorMsg
            )
        }
    }
}
