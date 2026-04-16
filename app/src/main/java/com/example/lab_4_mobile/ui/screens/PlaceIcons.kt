package com.example.lab_4_mobile.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.LocalDining
import androidx.compose.material.icons.filled.Park
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.lab_4_mobile.model.PlaceIconType

fun iconForPlace(type: PlaceIconType): ImageVector {
    return when (type) {
        PlaceIconType.COFFEE -> Icons.Default.Coffee
        PlaceIconType.RESTAURANT -> Icons.Default.LocalDining
        PlaceIconType.PARK -> Icons.Default.Park
        PlaceIconType.KIDS -> Icons.Default.ChildCare
    }
}
