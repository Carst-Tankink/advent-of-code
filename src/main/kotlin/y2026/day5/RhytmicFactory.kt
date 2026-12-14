package y2026.day5

import util.Solution

sealed interface Button
data class Append(val x: String) : Button
data class Mult(val x: Int) : Button
data class Div(val x: Int) : Button
data class Replace(val x: String, val y: String) : Button
data object Oct : Button
data object Bksp : Button

class RhythmicFactory(fileName: String?) : Solution<List<Button>, Long>(fileName) {
    override fun parse(line: String): List<Button> {
        return line.split(' ')
            .map { it.drop(1).dropLast(1) }
            .map {
                when {
                    it == "oct" -> Oct
                    it == "bksp" -> Bksp
                    it.startsWith("/") -> Div(it.drop(1).toInt())
                    it.startsWith("*") -> Mult(it.drop(1).toInt())
                    it.contains("->") -> {
                        val parts = it.split("->".toRegex())
                        Replace(parts[0], parts[1])
                    }

                    else -> Append(it)
                }
            }
    }

    private fun mashButtons(x: Long, buttons: List<Button>): Set<Long> {
        tailrec fun toOctal(num: Long, acc: String): String {
            return when (num) {
                0L if acc.isEmpty() -> "0"
                0L -> acc
                else -> {
                    val rem = num % 8
                    toOctal(num / 8, rem.toString() + acc)
                }
            }
        }
        return buttons.map {
            when (it) {
                is Append -> if (x == 0L) it.x.toLong() else (x.toString() + it.x).toLong()
                is Mult -> x * it.x
                is Div -> x / it.x
                is Replace -> {
                    x.toString()
                        .replace(it.x, it.y)
                        .toLong()
                }

                Oct -> toOctal(x, "").toLong()
                Bksp -> {
                    if (x < 10) 0 else x.toString().dropLast(1).toLong()
                }
            }
        }.toSet()
    }

    override fun solve1(data: List<List<Button>>): Long {
        val buttons = data.first()
        val pressOne = mashButtons(0, buttons)
        val pressTwo = pressOne.flatMap { mashButtons(it, buttons) }.toSet()
        val pressThree = pressTwo.flatMap { mashButtons(it, buttons) }.toSet()
        return pressThree.sum()
    }

    override fun solve2(data: List<List<Button>>): Long {
        val buttons = data.first()
        tailrec fun search(todo: Set<Long>, seen: Set<Long>): Set<Long> {
            return if (todo.isEmpty()) seen else {
                val head = todo.first()
                val tail = todo - head
                val newStates = mashButtons(head, buttons)
                    .filter { it <= 9999L }
                    .filter { it !in seen }
                search(tail + newStates, seen + newStates)
            }
        }

        return search(setOf(0), setOf(0)).sum()
    }
}