package y2026.day10

import util.Grid
import util.Helpers.Companion.toGrid
import util.Point
import util.Solution
import util.accumulateToGroups
import util.product
import kotlin.io.path.Path

enum class GridPoint {
    PATH,
    CRYSTAL,
    ROBOT,
    SHELTER;

    override fun toString(): String = when (this) {
        PATH -> "."
        CRYSTAL -> "#"
        ROBOT -> "@"
        SHELTER -> "S"
    }
}

class IcyExpanse(fileName: String?) : Solution<List<GridPoint>, Long>(fileName) {
    override fun parse(line: String): List<GridPoint> {
        return line.map {
            when (it) {
                '.' -> GridPoint.PATH
                '#' -> GridPoint.CRYSTAL
                '@' -> GridPoint.ROBOT
                'S' -> GridPoint.SHELTER
                else -> error("Unexpected char: $it")
            }
        }
    }

    override fun solve1(data: List<List<GridPoint>>): Long {
        fun shortestPaths(g: Grid<GridPoint>): Long {
            tailrec fun shortestPath(positions: Set<Point>, steps: Long, visited: Set<Point>): Long {
                return if (positions.any { g[it] == GridPoint.SHELTER }) steps else {
                    val newPoints = positions.flatMap { p ->
                        p.getNeighbours(true)
                            .filter { g[it] == GridPoint.PATH || g[it] == GridPoint.SHELTER }
                            .filterNot { it in visited }
                    }.toSet()

                    shortestPath(newPoints, steps + 1, visited + positions)
                }

            }

            return g.filter { it.value == GridPoint.ROBOT }
                .map { it.key }.sumOf {
                    shortestPath(setOf(it), 0L, emptySet())
                }
        }

        return data
            .map { it.ifEmpty { null } }
            .accumulateToGroups()
            .map { it.toGrid() }
            .map { shortestPaths(it) }
            .product()
    }

    override fun solve2(data: List<List<GridPoint>>): Long {
        val directions =  listOf(
            Point(0, -1),
            Point(1, 0),
            Point(0, 1),
            Point(-1, 0)
        )
        fun shortestPaths(g: Grid<GridPoint>): Long {
            tailrec fun shortestPath(positions: Set<List<Point>>, steps: Long, visited: Set<List<Point>>): Long {
                return if (positions.any { it.all { p -> g[p] == GridPoint.SHELTER } }) steps else {
                    val newPositions = directions.flatMap { d ->
                        positions.map { r ->
                            r.map {
                                val newPoint = it + d
                                val loc = g[newPoint]
                                if (loc == GridPoint.PATH || loc == GridPoint.SHELTER) newPoint else it
                            }
                        }
                            .filterNot { it in visited }
                    }.toSet()
                    shortestPath(newPositions, steps + 1, visited + positions)
                }

            }

            val robots = g.filter { it.value == GridPoint.ROBOT }.keys.toList()
            return shortestPath(setOf(robots), 0L, emptySet())
        }

        return data
            .map { it.ifEmpty { null } }
            .accumulateToGroups()
            .map { it.toGrid() }
            .map { shortestPaths(it) }
            .product()
    }
}