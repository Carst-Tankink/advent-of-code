package y2026.day10

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class IcyExpanseTest {

    val sample1 = IcyExpanse("/y2026/day10/sample")

    @Test
    fun sample1Star1() {
        assertEquals(48384, sample1.star1())
    }

    @Test
    fun sample1Star2() {
        assertEquals(11424, sample1.star2())

    }
}