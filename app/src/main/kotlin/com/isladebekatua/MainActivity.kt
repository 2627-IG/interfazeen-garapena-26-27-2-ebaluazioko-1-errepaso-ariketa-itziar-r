package com.isladebekatua


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.isladebekatua.model.GameModels
import com.isladebekatua.ui.theme.GameTheme
import com.isladebekatua.view.GameBottomBar
import com.isladebekatua.view.GameScreen
import com.isladebekatua.view.GameTopBar
import com.isladebekatua.view.HelpScreen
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
                    AppNavigation (navController, vm, state, innerPadding)
                }
            }
        }
    }
}

@Composable
fun AppNavigation(nv: NavHostController, vm: GameViewModel, state: GameModels.GameState, innerPadding: PaddingValues) {
    NavHost(nv, startDestination = "game", modifier = Modifier.padding(innerPadding) ) {
        composable("game") { GameScreen(state,vm)}
        composable("help") { HelpScreen(nv) }
    }
}

