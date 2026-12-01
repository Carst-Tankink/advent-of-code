import org.reflections.Reflections
import util.Solution
import java.lang.reflect.Constructor
import java.time.LocalDateTime
import kotlin.time.measureTime

fun main() {
    val (day, year) = getCurrentDayAndYear(Pair(8, 2025))
    solveDay(year, day) { s ->
        val solver = getConstructorOfDay(year, day).newInstance(s)
        solver
    }
}

private fun getCurrentDayAndYear(override: Pair<Int, Int>? = null): Pair<Int, Int> {
    val now = LocalDateTime.now()
    return override ?: Pair(now.dayOfMonth, now.year)
}

private fun getConstructorOfDay(year: Int, day: Int): Constructor<out Solution<*, *>> {
    val reflections = Reflections("y$year.day$day")
    return reflections.getSubTypesOf(Solution::class.java).first().getConstructor(String::class.java)
}

private fun <I, S> solveDay(year: Int, day: Int, constructor: (String) -> Solution<I, S>) {
    val dayPrefix = "/y$year/day$day/"
    constructor("${dayPrefix}sample1")
    constructor("${dayPrefix}sample2")
    val input = constructor("${dayPrefix}input")

    runSolution("Input star 1: ") { input.star1() }
    runSolution("Input star 2: ") { input.star2() }
}

private fun <S> runSolution(message: String, function: () -> S) {
    var solution: S
    val time = measureTime {
        solution = function()
    }

    println("$message$solution")
    println("Time: ${time.inWholeMilliseconds}ms (${time.inWholeMicroseconds}µs)")
}
