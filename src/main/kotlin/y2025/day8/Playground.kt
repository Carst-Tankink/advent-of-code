package y2025.day8

import util.Point3D
import util.Solution
import util.combinations
import util.product

class Playground(fileName: String?) : Solution<Point3D, Long>(fileName) {
    override fun parse(line: String): Point3D? {
        val values = line.split(',').map { it.toLong() }
        return Point3D(values[0], values[1], values[2])
    }

    override fun solve1(data: List<Point3D>): Long {
        return solution(data, 1000)
    }

    fun solution(data: List<Point3D>, connections: Int): Long {
        val neighbours = getConnections(data)
            .take(connections)

        val circuits: Set<Set<Point3D>> = neighbours.fold(emptySet()) { acc, (p1, p2) ->
            val circuits = acc.filter { p1 in it || p2 in it }.toSet()

            val newCircuit = buildSet {
                addAll(circuits.flatten())
                add(p1)
                add(p2)
            }
            (acc - circuits) + setOf(newCircuit)
        }


        return circuits.map { it.size.toLong() }.sortedDescending().take(3).product()
    }

    private fun getConnections(data: List<Point3D>): List<Pair<Point3D, Point3D>> = data
        .combinations()
        .sortedBy { it.first.distance(it.second) }


    override fun solve2(data: List<Point3D>): Long {
        val neighbours = getConnections(data)
        tailrec fun connect(acc: Set<Set<Point3D>>, remaining: List<Pair<Point3D, Point3D>>, lastConnected: Pair<Point3D, Point3D>? = null): Pair<Point3D, Point3D> {
            return if (acc.size == 1 && acc.first().size == data.size) lastConnected!! else {
                val connection = remaining.first()
                val circuits = acc.filter { connection.first in it || connection.second in it }.toSet()
                val newCircuit = buildSet {
                    addAll(circuits.flatten())
                    add(connection.first)
                    add(connection.second)
                }
                val newAcc = (acc - circuits) + setOf(newCircuit)
                connect(newAcc, remaining.drop(1), connection)
            }
        }

        val (first, second) = connect(emptySet(), neighbours)
        return first.x * second.x
    }
}