package com.reshme.nammapride

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.reshme.nammapride.navigation.ReshmeNavGraph
import com.reshme.nammapride.ui.theme.ReshmeNammaPrideTheme
import com.reshme.nammapride.viewmodel.ReshmeViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: ReshmeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ReshmeNammaPrideTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    ReshmeNavGraph(navController = navController, viewModel = viewModel)
                }
            }
        }
    }
}