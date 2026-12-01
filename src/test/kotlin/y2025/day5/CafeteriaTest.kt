package y2025.day5

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class CafeteriaTest {

    private val sample1 = Cafeteria("/y2025/day5/sample1")

    @Test
    fun sample1star1() {
        Assertions.assertEquals(3, sample1.star1())
    }

    @Test
    fun sample1star2() {
        Assertions.assertEquals(14, sample1.star2())
    }
}