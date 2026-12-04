package y2026.day4

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class PerilousPierTest {

    val sample1 = PerilousPier("y2026/day4/sample")

    @Test
    fun testMatcher() {
        assertTrue(sample1.matches("rgb", "rgbrgbrgbr"))
        assertTrue(sample1.matches("vr", "?rv"))
        assertTrue(sample1.matches("bvbg", "??bg?v??"))
        assertTrue(sample1.matches("b", "??????"))
    }

    @Test
    fun testMatcherLength() {
        assertEquals(3, sample1.matcherLength("rgbrgbrgbr"))
        assertEquals(2, sample1.matcherLength("?rv"))
        assertEquals(5, sample1.matcherLength("o??v???y"))
        assertEquals(1, sample1.matcherLength("???"))
    }


}