package y2025.day11

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class ReactorTest {
    private val sample1 = Reactor("/y2025/day11/sample1")

    @Test
    fun sample1star1() {
        Assertions.assertEquals(5, sample1.star1())
    }
}