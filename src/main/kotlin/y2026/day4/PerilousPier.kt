package y2026.day4

import util.Solution

class PerilousPier(fileName: String?) : Solution<String, Long>(fileName) {
    override fun parse(line: String): String = line

    override fun solve1(data: List<String>): Long {
        return data.sumOf {
            matcherLength(it)
        }
    }

    fun matcherLength(line: String): Long {
        val charsInLine = line.toSet().filter { it != '?' }
        fun buildPattern(pattern: String, remaining: String): Int {
            return if (matches(pattern, line)) pattern.length else {
                val head = remaining.first()
                val tail = remaining.drop(1)
                if (head == '?') {
                    charsInLine.minOf {
                        buildPattern(pattern + it, tail)
                    }
                } else {
                    buildPattern(pattern + head, tail)
                }
            }
        }
        return if (charsInLine.isEmpty()) 1 else {
            buildPattern("", line).toLong()
        }

    }

    tailrec fun matches(pattern: String, line: String): Boolean {
        return when {
            pattern.isEmpty() -> false
            line.isEmpty() -> true
            else -> {
                val head = line.first()
                val patternHead = pattern.first()
                if (head == '?' || head == patternHead) matches(pattern.drop(1) + patternHead, line.drop(1)) else
                    false
            }
        }
    }

    override fun solve2(data: List<String>): Long {
        TODO("Not yet implemented")
    }
}