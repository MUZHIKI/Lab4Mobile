package com.example.lab_4_mobile.ui.navigation

object AppRoute {
    const val HOME = "home"
    const val CATEGORIES = "categories"
    const val ABOUT = "about"
    const val SETTINGS = "settings"

    const val CATEGORY = "category/{categoryId}"
    const val PLACE_DETAIL = "place/{placeId}"

    fun category(categoryId: String): String = "category/$categoryId"
    fun placeDetail(placeId: String): String = "place/$placeId"
}
