package y2026.day1

import util.Solution

class DustyShed(fileName: String?) : Solution<Int, Int>(fileName) {
    override fun parse(line: String): Int {
        return line.toInt()
    }

    override fun solve1(data: List<Int>): Int {
        val counts = data.groupBy { it }
            .mapValues { it.value.size }
            .entries
            .sortedByDescending { it.value }
            .take(3)


        return counts.fold(1) { acc, entry -> acc * entry.key }
    }

    override fun solve2(data: List<Int>): Int {
        TODO("Not yet implemented")
    }

}