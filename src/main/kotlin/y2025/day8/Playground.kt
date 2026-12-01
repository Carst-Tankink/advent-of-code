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
        val neighbours = data
            .combinations()
            .sortedBy { it.first.distance(it.second) }
            .take(1000)

        val circuits: Set<Set<Point3D>> = neighbours.fold(emptySet()) { acc, (p1, p2) ->
            val circuits = acc.filter { p1 in it || p2 in it }.toSet()

            val newCircuit = buildSet {
                addAll(circuits.flatten())
                add(p1)
                add(p2)
            }
            (acc - circuits) + setOf(newCircuit)
        }


        return  circuits.map { it.size.toLong() }.sortedDescending().take(3).product()
    }


    override fun solve2(data: List<Point3D>): Long {
        TODO("Not yet implemented")
    }
}