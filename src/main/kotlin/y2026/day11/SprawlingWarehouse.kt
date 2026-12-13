package y2026.day11

import util.Solution
import java.util.concurrent.locks.Condition

enum class Conditional { GREATER, SMALLER }
enum class Operation { ADD, SUBSTRACT }

data class Instruction(
    val operation: Operation,
    val operand: Long,
    val condition: Pair<Conditional, Long>?
)

class SprawlingWarehouse(fileName: String?) : Solution<Instruction, Long>(fileName) {
    override fun parse(line: String): Instruction? {
        val regex = "acc = ((-?\\d+) - )?acc( \\+ (-?\\d+))?( if acc ([<>]) (-?\\d+))?".toRegex()
        val groups = regex.matchEntire(line)?.groups?.toList() ?: error("Could not match string $line")

        val (operation, operand) = if (groups[1] != null) {
            Operation.SUBSTRACT to groups[2]!!.value.toLong()
        } else {
            Operation.ADD to groups[4]!!.value.toLong()
        }

        val condition = when (groups[6]?.value) {
            null -> null
            "<" -> Conditional.SMALLER to groups[7]!!.value.toLong()
            ">" -> Conditional.GREATER to groups[7]!!.value.toLong()
            else -> error("Unmatched condition ${groups[6]}")
        }

        return Instruction(operation, operand, condition = condition)
    }

    override fun solve1(data: List<Instruction>): Long {
        return data.fold(2026L) { acc, instruction ->
            if (isTrue(instruction.condition, acc)) {
                when (instruction.operation) {
                    Operation.ADD -> acc + instruction.operand
                    Operation.SUBSTRACT -> instruction.operand - acc
                }
            } else acc
        }
    }

    private fun isTrue(condition: Pair<Conditional, Long>?, other: Long): Boolean {
        val (comparator, value) = condition?.first to condition?.second
        return when (comparator) {
            null -> true
            Conditional.SMALLER -> other < value!!
            Conditional.GREATER -> other > value!!
        }
    }

    override fun solve2(data: List<Instruction>): Long {
        val values = data.foldRight(setOf(2026L)) { (operation, operand, condition), acc ->
            val previousValues = acc.flatMap { value ->
                val previous = when (operation) {
                    Operation.ADD -> value - operand
                    Operation.SUBSTRACT -> operand - value
                }

                when {
                    condition == null -> setOf(previous)
                    isTrue(condition, previous) -> setOf(value, previous)
                    else -> setOf(value)
                }
            }

            previousValues.toSet()

        }
        return values.size.toLong()
    }
}