package com.isladebekatua


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.isladebekatua.model.GameModels
import com.isladebekatua.ui.theme.GameTheme
import com.isladebekatua.view.GameBottomBar
import com.isladebekatua.view.GameTopBar
import com.isladebekatua.view.RestartButton
import com.isladebekatua.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GameTheme {
                val vm: GameViewModel = viewModel()
                val state by vm.state.collectAsState()
                val navController = rememberNavController()
                //TO DO: MainActivity eta GameScreen bakarrik aldatu ditzakezu. vm eta state aldagaiak beharko dituzu.

                Scaffold(
                    topBar = { GameTopBar(navController) },
                    bottomBar = { GameBottomBar(state) },
                    floatingActionButton = { RestartButton(vm) }
                ) { innerPadding ->
                    AppNavigation ()

                }
            }
        }
    }
}

@Composable
fun AppNavigation(nv: NavHostController, vm: GameViewModel, state: GameModels.GameState, innerPadding: PaddingValues) {

}

