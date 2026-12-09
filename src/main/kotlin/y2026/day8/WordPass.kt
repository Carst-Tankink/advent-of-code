package y2026.day8

import util.Solution

sealed interface Parameter
data class Seed(val seed: String) : Parameter
data class Start(val start: Int) : Parameter
data class Length(val length: Int) : Parameter

class WordPass(fileName: String?) : Solution<Parameter, String>(fileName) {
    override fun parse(line: String): Parameter {
        val seed = "Seed: "
        val start = "Password start: "
        val length = "Password length: "
        return when {
            line.startsWith(seed) -> Seed(line.substringAfter(seed))
            line.startsWith(start) -> Start(line.substringAfter(start).toInt())
            line.startsWith(length) -> Length(line.substringAfter(length).toInt())
            else -> error("Unknown line start: $line")
        }
    }

    override fun solve1(data: List<Parameter>): String {
        val seed = (data.first() as Seed).seed
        val start = (data[1] as Start).start - 1
        val length = (data[2] as Length).length


        tailrec fun buildPassword(current: String, step: Int): String {
            return if (current.length >= start + length) {
                current.substring(start, start + length)
            } else {
                val startIndex = step - 1
                val copy = current.substring(startIndex, startIndex + step)
                buildPassword(current + copy.reversed(), step + 1)
            }
        }

        return buildPassword(seed, 1)
    }

    override fun solve2(data: List<Parameter>): String {
        val seed = (data.first() as Seed).seed
        val start = (data[1] as Start).start - 1 + 100000000000000
        val length = (data[2] as Length).length


        TODO()
    }
}