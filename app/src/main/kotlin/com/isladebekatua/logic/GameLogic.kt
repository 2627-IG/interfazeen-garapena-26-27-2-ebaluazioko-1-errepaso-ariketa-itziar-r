package com.isladebekatua.logic
import com.isladebekatua.model.GameModels.*
import kotlin.math.abs

class GameLogic {

// ---------- HASIERATZEA ----------

    /** Jokoaren hasierako egoera sortu 5x5 taularekin eta 4 altxor finkorekin */
    fun initialGameState(): GameState =
        GameState(
            board = createInitialBoard(),
            playerPos = Position(2, 2)
        )

    private fun createInitialBoard(): List<List<Tile>> {
        val treasurePositions = listOf(
            Position(0, 0), Position(0, 4),
            Position(4, 0), Position(4, 4)
        )

        var id = 0
        return List(5) { r ->
            List(5) { c ->
                Tile(
                    id = id++,
                    hasTreasure = treasurePositions.any { it.row == r && it.col == c }
                )
            }
        }
    }

// ---------- LAGUNTZA-FUNTZIOAK ----------

    /** Bi posizio ondoan dauden ala ez egiaztatzen du (goian, behean, ezker, eskuin) */
    fun isAdjacent(a: Position, b: Position): Boolean =
        (abs(a.row - b.row) + abs(a.col - b.col)) == 1

// ---------- TXANDAREN LOGIKA ----------

    /** Mugitu jokalaria adierazitako posiziora eta altxorra badago, bildu */
    fun applyMove(state: GameState, pos: Position): GameState {
        if (state.gameOver) return state

        val tile = state.board[pos.row][pos.col]
        if (tile.state == TileState.SUNK) return state
        if (!isAdjacent(state.playerPos, pos)) return state

        // Losetan altxorra badago, bildu
        var treasures = state.treasuresCollected
        val newBoard = state.board.mapIndexed { r, row ->
            row.mapIndexed { c, t ->
                if (r == pos.row && c == pos.col && t.hasTreasure && t.state != TileState.SUNK)
                    t.copy(hasTreasure = false)
                else t
            }
        }
        if (tile.hasTreasure) treasures++

        // Egoera eguneratu eta txandaren ondoko efektuak aplikatu (urperaketa)
        return afterPlayerAction(
            state.copy(
                board = newBoard,
                playerPos = pos,
                treasuresCollected = treasures,
                moves = state.moves + 1
            )
        )
    }

    /** Urez betetako loseta salbatu (FLOODED → NORMAL) */
    fun applyShoreUp(state: GameState, pos: Position): GameState {
        if (state.gameOver) return state

        val tile = state.board[pos.row][pos.col]
        if (tile.state != TileState.FLOODED) return state

        val newBoard = state.board.mapIndexed { r, row ->
            row.mapIndexed { c, t ->
                if (r == pos.row && c == pos.col)
                    t.copy(state = TileState.NORMAL)
                else t
            }
        }

        return afterPlayerAction(
            state.copy(
                board = newBoard,
                moves = state.moves + 1
            )
        )
    }

// ---------- TXANDAREN ONDOKO EFEKTUAK ----------

    /** Jokalariaren ekintzen ondoren gertatzen diren efektuak aplikatu */
    private fun afterPlayerAction(state: GameState): GameState {
        var newState = state

        // 4 mugimendu bakoitzeko, ur-maila igotzen da
        if (state.moves % 4 == 0) {
            newState = floodTiles(newState, newState.waterLevel + 1)
        }

        return checkEnd(newState)
    }

    /** Ur-mailaren arabera loseta ausaz inunda egiten ditu */
    private fun floodTiles(state: GameState, newWater: Int): GameState {
        val flat = state.board.flatten()
        val candidates = flat.filter { it.state != TileState.SUNK }.shuffled()
        val toFlood = candidates.take(newWater)

        val newBoard = state.board.map { row ->
            row.map { tile ->
                if (toFlood.any { it.id == tile.id }) {
                    when (tile.state) {
                        TileState.NORMAL -> tile.copy(state = TileState.FLOODED)
                        TileState.FLOODED -> tile.copy(state = TileState.SUNK)
                        TileState.SUNK -> tile
                    }
                } else tile
            }
        }

        return state.copy(board = newBoard, waterLevel = newWater)
    }

    /** Egiaztatu jokoak amaitu duen */
    private fun checkEnd(state: GameState): GameState {
        val playerTile = state.board[state.playerPos.row][state.playerPos.col]

        // Jokalariren loseta urperatzen bada, galtzen du
        if (playerTile.state == TileState.SUNK)
            return state.copy(gameOver = true, win = false)

        // 4 altxorrak bildu baditu, irabazten du
        if (state.treasuresCollected >= 4)
            return state.copy(gameOver = true, win = true)

        return state
    }

}
