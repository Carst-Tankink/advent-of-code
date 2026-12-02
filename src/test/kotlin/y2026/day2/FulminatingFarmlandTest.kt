package y2026.day2

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class FulminatingFarmlandTest {

    @Test
    fun star1Samples() {
        assertEquals(11, FulminatingFarmland("/y2026/day2/sample1").star1())
        assertEquals(30, FulminatingFarmland("/y2026/day2/sample2").star1())
        assertEquals(35, FulminatingFarmland("/y2026/day2/sample3").star1())
    }

    @Test
    fun star2Samples() {
        assertEquals(32, FulminatingFarmland("/y2026/day2/sample4").star2())
        assertEquals(33, FulminatingFarmland("/y2026/day2/sample5").star2())
        assertEquals(55, FulminatingFarmland("/y2026/day2/sample6").star2())
        assertEquals(103, FulminatingFarmland("/y2026/day2/sample7").star2())
    }
}