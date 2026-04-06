package com.example.izhevskguide.viewmodel

import androidx.lifecycle.ViewModel
import com.example.izhevskguide.data.Category
import com.example.izhevskguide.data.DataProvider
import com.example.izhevskguide.data.Place
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AppUiState(
    val selectedCategoryId: Int? = null,
    val selectedPlaceId: Int? = null,
    val isDrawerOpen: Boolean = false,
    val selectedBottomNavIndex: Int = 0
)

class MainViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    val categories: List<Category> = DataProvider.categories
    val places: List<Place> = DataProvider.places

    fun selectCategory(categoryId: Int?) {
        _uiState.value = _uiState.value.copy(selectedCategoryId = categoryId)
    }

    fun selectPlace(placeId: Int?) {
        _uiState.value = _uiState.value.copy(selectedPlaceId = placeId)
    }

    fun setDrawerOpen(isOpen: Boolean) {
        _uiState.value = _uiState.value.copy(isDrawerOpen = isOpen)
    }

    fun setBottomNavIndex(index: Int) {
        _uiState.value = _uiState.value.copy(selectedBottomNavIndex = index)
    }

    fun getPlacesByCategory(categoryId: Int): List<Place> {
        return DataProvider.getPlacesByCategory(categoryId)
    }

    fun getPlaceById(placeId: Int): Place? {
        return DataProvider.getPlaceById(placeId)
    }

    fun getCategoryById(categoryId: Int): Category? {
        return DataProvider.getCategoryById(categoryId)
    }

    fun getTopPlaces(count: Int = 5): List<Place> {
        return DataProvider.getTopPlaces(count)
    }
}
