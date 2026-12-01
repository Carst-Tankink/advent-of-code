package y2025.day9

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class MovieTheaterTest {
    private val sample1 = MovieTheater("/y2025/day9/sample1")

    @Test
    fun sample1star1() {
        Assertions.assertEquals(50, sample1.star1())
    }
}