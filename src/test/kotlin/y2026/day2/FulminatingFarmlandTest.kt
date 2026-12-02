package y2026.day2

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class FulminatingFarmlandTest {

    val sample1 = FulminatingFarmland("/y2026/day2/sample1")
    val sample2 = FulminatingFarmland("/y2026/day2/sample2")
    val sample3 = FulminatingFarmland("/y2026/day2/sample3")

    @Test
    fun star1Samples() {
        assertEquals(11, sample1.star1())
        assertEquals(30, sample2.star1())
        assertEquals(35, sample3.star1())
    }
}