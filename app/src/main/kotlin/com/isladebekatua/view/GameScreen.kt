package com.isladebekatua.view

import android.content.Intent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.isladebekatua.viewmodel.GameViewModel
import com.isladebekatua.model.GameModels.GameState
import com.isladebekatua.model.GameModels.Tile
import com.isladebekatua.R
import com.isladebekatua.model.GameModels
import com.isladebekatua.model.GameModels.ActionMode


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(state: GameState, vm: GameViewModel = viewModel()) {

    GameBody(state, vm)

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameTopBar(navController: NavController) {
    //TO DO: Gehitu beharrezkoa nabigazio barran

    /*TO DO: Pertsonalizatu kolore hau gure estiloaren arabera
    colors = TopAppBarDefaults.mediumTopAppBarColors(
        containerColor = Color(0xFF4CAF50),
        titleContentColor = Color.White
)
)*/

    TopAppBar(
        title = {
            Text(
                text = "Isla Debekatua",
                color = MaterialTheme.colorScheme.onPrimary
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimary
        ),
        actions = {
            IconButton(onClick = {
                navController.navigate("help") {
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            }) {
                Icon(
                    painter = painterResource(R.drawable.info),
                    contentDescription = "Help"
                )
            }
            IconButton(onClick = {
                navController.navigate("game") {
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            }) {
                Icon(
                    painter = painterResource(R.drawable.home),
                    contentDescription = "Game"
                )
            }

            ShareButton()

        }
    )

}


@Composable
fun GameBottomBar(state: GameState) {
    BottomAppBar(
        containerColor = MaterialTheme.colorScheme.primary//TO DO: Aldatu kolorea gure gaia kontuan hartuta pertsonalizatutako baten alde
    ) {
        //TO DO: Gehitu altxorren kontagailua eta ur-mailaren kontagailua, viewModel-ean kalkulatzen dena;
        //gehitu modifier bat 8.dp paddingarekin
        Text(
            "Altxorrak: ${state.treasuresCollected}   Ura: ${state.waterLevel}",
            modifier = Modifier.padding(8.dp),
            color = MaterialTheme.colorScheme.onPrimary
        )
    }
}

@Composable
fun RestartButton(vm: GameViewModel) {
    //TO DO: Sortu floating action button-a (gehitu ikono bat) eta egin jokoak berrabiaraztea gainean klik egiterakoan,
    // gogoratu funtzionalitate hori jadanik programatuta dagoela.

    FloatingActionButton(onClick = { vm.restart() }) {
        Icon(
            painter = painterResource(R.drawable.rounded_360_24),
            contentDescription = "Restart"
        )
    }
}

@Composable
fun GameBody(state: GameState, vm: GameViewModel) {
    //TO DO: Pentsatu egitura egokia leihoa muntatzeko.
    //Gehitu padding eta konfiguratu ahalik eta zabalena izan dadin
    //Eta horizontalki erdian egon dadin
    //Saiatu leihoaren osagai guztiak pilatu ez daitezen
    //Gehitu 2 botoi jokalariak aukeratu dezan mugitu egingo duen edo loseta salbatuko duen. (Erabili setAction funtzioa).
    //eta kolorea aldatu hautatua den ala ez erakusteko.
    //Marraztu loseten taula (karratuak) eta losetak (tile). Losetak eta taula GameModels-en dagoen egitura batean daude,
    //GameViewModel-tik atzitzen dena; Gomendioa: TileView funtzioa erabili eta osatu.
    //TileView-ren hasPlayer atributuarentzat konparatu posizio bakoitza state.playerPos-ekin honela:
    /* TileView(
                        tile = tile,
                        hasPlayer = state.playerPos == Position(r, c),
                        onClick = { vm.onTileSelected(Position(r, c)) }
                    )*/
    //Gehitu ur-mailaren progressbar-a, datu hori state.waterLevel-en gordetzen da.
    //Kalkulatu aurrerapena: uneko ur maila / max maila (10)
    //Gehitu mezu bat, jolasa amaitzean bakarrik ikusgai egongo dena
    //Irabazi baduzu (state.win) jarri \"irabazi duzu\", bestela \"galdu duzu\" titleLarge moduan eta gaia aplikatuz.

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ActionSelector(state.actionMode, vm)

        state.board.forEachIndexed { r, row ->
            Row {
                row.forEachIndexed { c, tile ->
                    TileView(
                        tile = tile,
                        hasPlayer = state.playerPos == GameModels.Position(r, c),
                        onClick = { vm.onTileSelected(GameModels.Position(r,c)) }
                    )
                }
            }
        }
    }
}


@Composable
fun TileView(tile: Tile, hasPlayer: Boolean, onClick: () -> Unit) {
    //Ezarri loseta bakoitzak kolorea aldatzeko bere egoeraren arabera: TileState.NORMAL, TileState.FLOODED edo TileState.SUNK
    //Sortu kasilla bakoitza 56.dp tamainarekin
    //2.dp padding-a
    //Bakarrik klikatu daiteke losetaren egoera TileState.SUNK ez bada
    //Losetak jokalaria badu (hasPlayer), gehitu tximinoaren irudia
    //Losetak altxorra badu, gehitu bananaren irudia

}


@Composable
fun HelpScreen(navController: NavController) {
    /* Sortu help screen bat informazio ikonoaren bidez eskuragarri egongo dena
        edukia hau izan dezake:
        \"1. Bildu 4 altxorrak.\n\" +
        \"2. Losetak urperatzea ekidin.\n\" +
        \"3. Ihes egin ura gehiegi igo aurretik.\"
     */
    //eta atzera bueltatzeko botoi bat

}

@Composable
fun ShareButton() {
    val context = LocalContext.current

    IconButton(onClick = {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(
                Intent.EXTRA_TEXT,
                "Begira Isla Debekatuaren jokoa!"
            )
            putExtra(Intent.EXTRA_SUBJECT, "Isla Debekatua - Jokoa")
        }
        context.startActivity(
            Intent.createChooser(shareIntent, "Jokoa partekatu")
        )
    }) {
        Icon(
            painter = painterResource(R.drawable.share),
            contentDescription = "Game"
        )
    }
}

@Composable
fun ActionSelector(actionMode: ActionMode, vm: GameViewModel) {
    Row{
        Button(
            onClick = { vm.setAction(ActionMode.MOVE) },
            colors = ButtonDefaults.buttonColors(
                containerColor =
                    if (actionMode == ActionMode.MOVE) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.background
            ),
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                text = "Mugitu",
                color =
                    if (actionMode == ActionMode.MOVE) MaterialTheme.colorScheme.onPrimary
                    else MaterialTheme.colorScheme.onBackground)

        }

        Button(
            onClick = { vm.setAction(ActionMode.SHORE_UP) },
            colors = ButtonDefaults.buttonColors(
                containerColor =
                    if (actionMode == ActionMode.SHORE_UP) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.background
            ),
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                text = "Salbatu",
                color =
                    if (actionMode == ActionMode.SHORE_UP) MaterialTheme.colorScheme.onPrimary
                    else MaterialTheme.colorScheme.onBackground)

        }
    }
}
