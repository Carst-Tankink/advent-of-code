package y2025.day8

import util.Point3D
import util.Solution
import util.combinations

class Playground(fileName: String?) : Solution<Point3D, Long>(fileName) {
    override fun parse(line: String): Point3D? {
        val values = line.split(',').map { it.toLong() }
        return Point3D(values[0], values[1], values[2])
    }

    override fun solve1(data: List<Point3D>): Long {
        TODO("Not yet implemented")
    }


    override fun solve2(data: List<Point3D>): Long {
        TODO("Not yet implemented")
    }
}