package com.example.lab_4_mobile.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.lab_4_mobile.data.LocalCityDataProvider
import com.example.lab_4_mobile.model.Category
import com.example.lab_4_mobile.model.Place
import com.example.lab_4_mobile.ui.navigation.AppRoute

class CityViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val categories: List<Category> = LocalCityDataProvider.categories
    private val places: List<Place> = LocalCityDataProvider.places

    var selectedBottomRoute by mutableStateOf(
        savedStateHandle[KEY_BOTTOM_ROUTE] ?: AppRoute.HOME
    )
        private set

    var drawerOpen by mutableStateOf(
        savedStateHandle[KEY_DRAWER_OPEN] ?: false
    )
        private set

    var darkThemeEnabled by mutableStateOf(
        savedStateHandle[KEY_DARK_THEME] ?: false
    )
        private set

    var familyModeEnabled by mutableStateOf(
        savedStateHandle[KEY_FAMILY_MODE] ?: false
    )
        private set

    val orderedCategories: List<Category>
        get() = if (familyModeEnabled) {
            categories.sortedBy { if (it.id == "kids") 0 else 1 }
        } else {
            categories
        }

    fun onBottomSelected(route: String) {
        selectedBottomRoute = route
        savedStateHandle[KEY_BOTTOM_ROUTE] = route
    }

    fun updateDrawerOpenState(isOpen: Boolean) {
        drawerOpen = isOpen
        savedStateHandle[KEY_DRAWER_OPEN] = isOpen
    }

    fun updateDarkTheme(enabled: Boolean) {
        darkThemeEnabled = enabled
        savedStateHandle[KEY_DARK_THEME] = enabled
    }

    fun updateFamilyMode(enabled: Boolean) {
        familyModeEnabled = enabled
        savedStateHandle[KEY_FAMILY_MODE] = enabled
    }

    fun categoryById(categoryId: String): Category? = categories.firstOrNull { it.id == categoryId }

    fun placesByCategory(categoryId: String): List<Place> = places.filter { it.categoryId == categoryId }

    fun placeById(placeId: String): Place? = places.firstOrNull { it.id == placeId }

    companion object {
        private const val KEY_BOTTOM_ROUTE = "key_bottom_route"
        private const val KEY_DRAWER_OPEN = "key_drawer_open"
        private const val KEY_DARK_THEME = "key_dark_theme"
        private const val KEY_FAMILY_MODE = "key_family_mode"
    }
}
