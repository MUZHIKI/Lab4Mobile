package com.example.lab_4_mobile.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Place(
    val id: String,
    val categoryId: String,
    @StringRes val nameRes: Int,
    @StringRes val descriptionRes: Int,
    @DrawableRes val imageRes: Int,
    val iconType: PlaceIconType
)
