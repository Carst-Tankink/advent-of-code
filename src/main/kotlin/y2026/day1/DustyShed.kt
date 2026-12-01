package y2026.day1

import util.Solution
import util.product

class DustyShed(fileName: String?) : Solution<Int, Int>(fileName) {
    override fun parse(line: String): Int {
        return line.toInt()
    }

    override fun solve1(data: List<Int>): Int = data.sortedProduct { -it.value }

    override fun solve2(data: List<Int>): Int = data.sortedProduct { it.value }

    private fun List<Int>.sortedProduct(sortFunction: (Map.Entry<Int, Int>) -> Int?): Int = this.groupBy { it }
        .mapValues { it.value.size }
        .entries
        .sortedBy(sortFunction)
        .take(3)
        .map { it.key }
        .product()


}