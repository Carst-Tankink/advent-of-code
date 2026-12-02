package y2026.day2

import util.Solution

class FulminatingFarmland(fileName: String?) : Solution<String, Long>(fileName) {
    override fun parse(line: String): String = line

    override fun solve1(data: List<String>): Long {
        val steps = data.first()
            .map {
                when (it) {
                    'r' -> 0
                    'o' -> 1
                    'y' -> 2
                    'g' -> 3
                    'b' -> 4
                    'v' -> 5
                    else -> error("Unexpected character $it")
                }
            }
        return (listOf(0) + steps).zipWithNext()
            .fold(0L) {acc, (curr, next) ->
                val move = next - curr
                acc + if (move > 0) move else (6 + move)
            }
    }

    override fun solve2(data: List<String>): Long {
        TODO("Not yet implemented")
    }
}