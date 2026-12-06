package y2026.day6

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class ObscuredAirfieldTest {

    val sample1 = ObscuredAirfield("/y2026/day6/sample1")

    @Test
    fun star1() {
        assertEquals(6, sample1.star1())
    }
}