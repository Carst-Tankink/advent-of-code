package y2026.day9

import util.Grid
import util.Helpers.Companion.printGrid
import util.Helpers.Companion.toGrid
import util.Point
import util.Solution

enum class Board(val visual: Char) {
    OBSTRUCTION('#'),
    DAMAGED('.'),
    VERTICAL('|'),
    HORIZONTAL('-'),
    CORNER_BR('F'),
    CORNER_BL('7'),
    CORNER_AR('L'),
    CORNER_AL('J');

    override fun toString(): String {
        return visual.toString()
    }
}

class PeacefulParlor(fileName: String?) : Solution<List<Board>, Long>(fileName) {
    override fun parse(line: String): List<Board> = line.map { c ->
        Board.entries.first { it.visual == c }
    }

    /** Test if `piece` at `pos1` connects to `pos2`
     */
    private fun connects(piece: Board, pos1: Point, pos2: Point): Boolean {
        if (pos1.manhattanDistance(pos2) != 1L) {
            error("Points too far apart $pos1 and $pos2")
        } else {
            return when (piece) {
                Board.OBSTRUCTION -> false
                Board.DAMAGED -> true
                Board.VERTICAL -> pos1.x == pos2.x
                Board.HORIZONTAL -> pos1.y == pos2.y
                Board.CORNER_BR -> (pos1.x == pos2.x && pos1.y < pos2.y) || (pos1.x < pos2.x && pos1.y == pos2.y)
                Board.CORNER_BL -> (pos1.x == pos2.x && pos1.y < pos2.y ) || (pos2.x < pos1.x && pos1.y == pos2.y)
                Board.CORNER_AR -> (pos1.x == pos2.x && pos1.y > pos2.y) || (pos1.x < pos2.x && pos1.y == pos2.y)
                Board.CORNER_AL -> (pos1.x == pos2.x && pos1.y > pos2.y) || (pos2.x < pos1.x && pos1.y == pos2.y)
            }
        }
    }

    override fun solve1(data: List<List<Board>>): Long {
        val pieces = Board.entries.filter { it != Board.OBSTRUCTION  && it != Board.DAMAGED }

        tailrec fun deducePieces(board: Grid<Board>): Grid<Board> {
            println("Board\n${printGrid(board)}")
            val newPieces: Grid<Board> = board.entries.mapNotNull { (key, value) ->
                if (value != Board.DAMAGED) null else {
                    val connectableNeighbours = key
                        .getNeighbours(true)
                        .associateWith { board[it] }
                        .filter { (loc, v) ->
                            (v != null) && connects(v, loc, key)
                        }.keys

                    if (connectableNeighbours.size == 2) {
                        val neighbour1 = connectableNeighbours.first()
                        val neighbour2 = connectableNeighbours.drop(1).first()


                        val piece = pieces.find {
                            connects(it, key, neighbour1) &&
                                    connects(it, key, neighbour2)
                        }

                        piece?.let { key to it }
                    } else {
                        null
                    }
                }
            }.toMap()

            return if (newPieces.isEmpty()) board else {
                val newBoard = board + newPieces
                deducePieces(newBoard)
            }
        }

        val finalBoard = deducePieces(data.toGrid())


        TODO("Not yet implemented")
    }

    override fun solve2(data: List<List<Board>>): Long {
        TODO("Not yet implemented")
    }
}