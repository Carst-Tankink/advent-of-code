package y2026.day6

import util.Facing
import util.Grid
import util.Helpers.Companion.printGrid
import util.Point
import util.Solution
import util.height
import util.width

class ObscuredAirfield(fileName: String?) : Solution<List<Pair<Int, Int>>, Int>(fileName) {
    override fun parse(line: String): List<Pair<Int, Int>>? {
        val (lhs, rhs) = line.split("-")

        return rhs.split(",").map {
            lhs.toInt() to it.toInt()
        }
    }

    override fun solve1(data: List<List<Pair<Int, Int>>>): Int {
        val connections = data.flatten()
        val ids: Set<Int> = connections.flatMap { setOf(it.first, it.second) }.toSet()
        val adjacent: Map<Int, Set<Int>> = ids.associateWith {
            connections.mapNotNull { (l, r) ->
                when (it) {
                    l -> r
                    r -> l
                    else -> null
                }
            }.toSet()
        }

        val corners = ids.filter { (adjacent[it]?.size ?: 0) == 2 }
        val edgePieces = ids.filter { (adjacent[it]?.size ?: 0) == 3 }
        val inner = ids.filter { (adjacent[it]?.size ?: 0) == 4 }

        tailrec fun buildEdges(
            acc: Grid<Int>,
            previousPoint: Point,
            remaining: List<Int>,
            direction: Facing
        ): Grid<Int> {
            return if (remaining.isEmpty()) acc else {
                val newPosition = previousPoint + direction.vector

                val newValue = remaining.find { it in adjacent[acc[previousPoint]!!]!! }!!
                val newDirection = if (newValue in corners) {
                    direction.turnRight()
                } else direction

                buildEdges(
                    acc + (newPosition to newValue),
                    newPosition,
                    remaining - newValue,
                    newDirection
                )
            }
        }


        val corner = corners.first()
        val point = Point(0, 0)
        val edges = buildEdges(
            acc = mapOf(point to corner),
            previousPoint = point,
            remaining = (corners + edgePieces) - corner,
            direction = Facing.RIGHT
        )


        tailrec fun fillInner(
            acc: Grid<Int>,
            point: Point,
            remaining: Set<Int>
        ): Grid<Int> {
            return if (remaining.isEmpty()) acc else {
                val left = acc[point - Point(1, 0)]!!
                val top = acc[point - Point(0, 1)]!!

                val value = remaining.find { it in adjacent[left]!! && it in adjacent[top]!! }

                val nextPoint = if (point.x < acc.width() - 2) point + Point(1, 0) else Point(1, point.y + 1)
                fillInner(
                    acc + (point to value!!),
                    nextPoint,
                    remaining - value
                )
            }
        }

        val grid = fillInner(
            edges,
            Point(1, 1),
            inner.toSet()
        )

        val middle = Point(grid.width() / 2, grid.height() / 2)

        return grid[middle]!!
    }

    override fun solve2(data: List<List<Pair<Int, Int>>>): Int {
        TODO("Not yet implemented")
    }
}