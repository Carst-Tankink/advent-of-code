package y2026.day3

import util.Helpers.Companion.toGrid
import util.Point
import util.Solution

class FoggyForest(fileName: String?) : Solution<List<Boolean>, Long>(fileName) {
    override fun parse(line: String): List<Boolean> = line.map { it == '#' }.toList()

    override fun solve1(data: List<List<Boolean>>): Long {

        val trees = data .flatMapIndexed { y, l ->
            l.mapIndexed { x, c -> if (c) Point(x, y) else null }
        }.filterNotNull()


        val countSquares = trees.fold(0L) { acc, point ->
            acc + squares(point, trees)
        }


        return countSquares
    }

    private fun squares(point: Point, trees: List<Point>): Int {
        val pointsOnRow = trees.filter{it.y == point.y && it.x > point.x }

        val squares = pointsOnRow.count { p ->
            val distance = p.x - point.x
            trees.contains(Point(point.x, point.y + distance)) &&
            trees.contains(Point(p.x, point.y + distance))
        }

        return squares
    }

    override fun solve2(data: List<List<Boolean>>): Long {
        TODO("Not yet implemented")
    }
}