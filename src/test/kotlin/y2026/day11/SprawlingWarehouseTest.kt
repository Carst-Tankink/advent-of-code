package y2026.day11

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class SprawlingWarehouseTest {

    val sample = SprawlingWarehouse("/y2026/day11/sample")

    @Test
    fun sample1star1() {
        assertEquals(3545, sample.star1())
    }

    @Test
    fun sample1star2() {
        assertEquals(40, sample.star2())
    }
}