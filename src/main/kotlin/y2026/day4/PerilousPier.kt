package y2026.day4

import util.Solution

class PerilousPier(fileName: String?) : Solution<String, Int>(fileName) {
    override fun parse(line: String): String = line

    override fun solve1(data: List<String>): Int {
        return data.sumOf {
            matcherLength(it)
        }
    }

    override fun solve2(data: List<String>): Int {
        return matcherLength(data.joinToString(""))
    }

    fun matcherLength(line: String): Int = (1..line.length).first { size ->
        val pattern = "?".repeat(size)

        tailrec fun canMatch(pattern: String, l: List<String>): Boolean {

            return if (l.isEmpty()) true else {
                val head = l.first().toList()

                tailrec fun matchPairs(
                    pattern: String,
                    pairs: List<Pair<IndexedValue<Char>, Char>>
                ): Pair<Boolean, String> {
                    return if (pairs.isEmpty()) true to pattern else {
                        val (patternHead, listHead) = pairs.first()

                        when {
                            listHead == '?' -> matchPairs(pattern, pairs.drop(1))
                            patternHead.value == '?' -> {
                                val newPattern =
                                    pattern
                                        .mapIndexed { index, ch -> if (index == patternHead.index) listHead else ch }
                                        .joinToString(separator = "")
                                matchPairs(newPattern, pairs.drop(1))
                            }

                            patternHead.value == listHead -> matchPairs(pattern, pairs.drop(1))
                            patternHead.value != listHead -> false to pattern
                            else -> error("Unexpected combination ${pairs.first()}")
                        }

                    }
                }

                val (valid, newPattern) = matchPairs(pattern, pattern.withIndex().zip(head))
                if (valid) canMatch(newPattern, l.drop(1)) else false
            }
        }

        canMatch(pattern, line.chunked(size))
    }

}