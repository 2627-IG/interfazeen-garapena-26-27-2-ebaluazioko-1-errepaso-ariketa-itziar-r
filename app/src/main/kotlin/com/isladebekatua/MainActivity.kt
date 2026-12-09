package com.isladebekatua


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.isladebekatua.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val vm: GameViewModel = viewModel()
            val state by vm.state.collectAsState()
            //TO DO: MainActivity eta GameScreen bakarrik aldatu ditzakezu. vm eta state aldagaiak beharko dituzu.

        }
    }
}

