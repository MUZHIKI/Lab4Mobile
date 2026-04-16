package com.example.lab_4_mobile.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.lab_4_mobile.R

data class BottomDestination(
    val route: String,
    @StringRes val titleRes: Int,
    val icon: ImageVector
)

val bottomDestinations = listOf(
    BottomDestination(AppRoute.HOME, R.string.bottom_home, Icons.Default.Home),
    BottomDestination(AppRoute.CATEGORIES, R.string.bottom_categories, Icons.Default.Category),
    BottomDestination(AppRoute.ABOUT, R.string.about_title, Icons.Default.Info),
    BottomDestination(AppRoute.SETTINGS, R.string.settings_title, Icons.Default.Settings)
)
