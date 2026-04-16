package com.example.lab_4_mobile.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Category(
    val id: String,
    @StringRes val titleRes: Int,
    @StringRes val subtitleRes: Int,
    @DrawableRes val imageRes: Int
)
