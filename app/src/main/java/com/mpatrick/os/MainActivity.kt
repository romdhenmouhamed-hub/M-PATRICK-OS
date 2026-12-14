package com.mpatrick.os

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mpatrick.os.ui.AssistantViewModel
import com.mpatrick.os.ui.MPatrickApp
import com.mpatrick.os.ui.theme.MPatrickTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MPatrickTheme {
                val viewModel: AssistantViewModel = viewModel()
                MPatrickApp(viewModel = viewModel)
            }
        }
    }
}
