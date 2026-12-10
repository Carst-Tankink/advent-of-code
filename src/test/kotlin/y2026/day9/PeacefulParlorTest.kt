package y2026.day9

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class PeacefulParlorTest {

    val sample1 = PeacefulParlor("/y2026/day9/sample1")

    @Test
    fun sample1star1() {
        assertEquals(1853455, sample1.star1())
    }
}