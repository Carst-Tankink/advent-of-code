package y2026.day7

import util.Point
import util.Solution

sealed interface Direction
data class Absolute(val p: Point) : Direction
data class Relative(val item: String, val direction: Point) : Direction
data class Between(val a: String, val b: String) : Direction

data class Instruction(
    val item: String,
    val direction: Direction
)

class LavaFlows(fileName: String?) : Solution<Instruction, Point>(fileName) {
    override fun parse(line: String): Instruction? {
        val label = line.takeWhile { it != ' ' }
        val next = line.drop(label.length + 4)
        val direction: Direction = when {
            next.startsWith("at") -> {
                val coords = next.drop(3).split(',')
                Absolute(Point(coords[0].toInt(), coords[1].toInt()))
            }

            next.startsWith("between") -> {
                val locations = next.drop("between ".length)
                val first = locations.takeWhile { it != ' ' }
                val second = locations.drop(first.length + " and ".length)
                Between(first, second)
            }

            else -> {
                val coordsLine = next.takeWhile { it != ' ' }
                val coords = coordsLine.split(',')
                val label = next.drop(coordsLine.length + 6)
                Relative(
                    item = label,
                    direction = Point(coords[0].toInt(), coords[1].toInt())
                )
            }
        }

        return Instruction(label, direction)
    }

    override fun solve1(data: List<Instruction>): Point {
        val instructions = data.associate { it.item to it.direction }
        fun resolveInstructions(label: String): Point {
            val ins = instructions[label]
            if (ins == null) {
                error("Unknown label: $label")
            }

            return when (ins) {
                is Absolute -> ins.p
                is Relative -> {
                    val other = resolveInstructions(ins.item)
                    other + ins.direction
                }

                is Between -> {
                    val first = resolveInstructions(ins.a)
                    val second = resolveInstructions(ins.b)

                    Point(
                        (first.x + second.x) / 2,
                        (first.y + second.y) / 2
                    )
                }
            }
        }
        return resolveInstructions("SHOVEL")
    }

    override fun solve2(data: List<Instruction>): Point {
        TODO("Not yet implemented")
    }
}