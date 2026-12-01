package y2026.day1

import util.Solution
import util.product

class DustyShed(fileName: String?) : Solution<Int, Int>(fileName) {
    override fun parse(line: String): Int {
        return line.toInt()
    }

    override fun solve1(data: List<Int>): Int {

        return entries(data)
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key }
            .product()
    }

    override fun solve2(data: List<Int>): Int {
        return entries(data)
            .sortedBy { it.value }
            .take(3)
            .map { it.key }
            .product()
    }

    private fun entries(data: List<Int>): Set<Map.Entry<Int, Int>> = data.groupBy { it }
        .mapValues { it.value.size }
        .entries



}