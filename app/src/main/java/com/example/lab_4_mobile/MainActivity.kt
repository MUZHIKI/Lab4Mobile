package com.example.lab_4_mobile

import android.os.Bundle
import androidx.activity.viewModels
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.lab_4_mobile.ui.navigation.CityApp
import com.example.lab_4_mobile.ui.theme.Lab_4_mobileTheme
import com.example.lab_4_mobile.ui.viewmodel.CityViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: CityViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab_4_mobileTheme(darkTheme = viewModel.darkThemeEnabled) {
                CityApp(viewModel = viewModel)
            }
        }
    }
}
