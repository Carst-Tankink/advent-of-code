package y2026.day2

import util.Solution

class FulminatingFarmland(fileName: String?) : Solution<String, Long>(fileName) {
    override fun parse(line: String): String = line

    override fun solve1(data: List<String>): Long {
        val input = data.first()
        return countSteps(input)
    }

    private fun countSteps(input: String): Long {
        val steps = input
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
            .fold(0L) { acc, (curr, next) ->
                val move = next - curr
                acc + if (move > 0) move else (6 + move)
            }
    }

    override fun solve2(data: List<String>): Long {
        val input = data.first()
        val occurrences: Map<Char, Int> = input.groupingBy { it }.eachCount()


        fun seedList(character: Char): List<Char> = List(occurrences[character] ?: 0) { character }

        val newList =
            buildList {
                addAll(seedList('r'))
                addAll(seedList('v'))
                addAll(seedList('b'))
                addAll(seedList('g'))
                addAll(seedList('y'))
                addAll(seedList('o'))
            }.joinToString("")


        return countSteps(newList)
    }
}