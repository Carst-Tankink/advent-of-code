package y2026.day3

import util.Point
import util.Solution

class FoggyForest(fileName: String?) : Solution<List<Boolean>, Long>(fileName) {
    override fun parse(line: String): List<Boolean> = line.map { it == '#' }.toList()

    override fun solve1(data: List<List<Boolean>>): Long {
        val trees = data.flatMapIndexed { y, l ->
            l.mapIndexed { x, c -> if (c) Point(x, y) else null }
        }.filterNotNull()

        return trees.fold(0L) { acc, point ->
            acc + squares(point, trees)
        }
    }

    private fun squares(point: Point, trees: List<Point>): Int {
        val pointsOnRow = trees.filter { it.y == point.y && it.x > point.x }

        return pointsOnRow.count { p ->
            val distance = p.x - point.x
            trees.contains(Point(point.x, point.y + distance)) &&
                    trees.contains(Point(p.x, point.y + distance))
        }
    }

    override fun solve2(data: List<List<Boolean>>): Long {
        val trees = data.flatMapIndexed { y, l ->
            l.mapIndexed { x, c -> if (c) Point(x, y) else null }
        }.filterNotNull()

        return trees.fold(0L) { acc, point ->
            acc + rotatedSquares(point, trees)
        }
    }

    private fun rotatedSquares(point: Point, trees: List<Point>): Int {
        val otherPoints = trees.filter { it.y >= point.y && it.x >= point.x }
        val otherTrees = trees.filter { it.y >   point.y }

        return otherPoints.count {
            val distX = it.x - point.x
            val distY = it.y - point.y

            val p3 = Point(it.x - distY, it.y + distX)
            val p4 = Point(p3.x - distX, p3.y - distY)


            p3 in otherTrees && p4 in otherTrees
        }

    }
}