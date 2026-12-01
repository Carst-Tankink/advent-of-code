package y2025.day6

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class TrashCompactorTest {

    private val sample1 = TrashCompactor("/y2025/day6/sample1")

    @Test
    fun sample1star1() {
        Assertions.assertEquals(4277556, sample1.star1())
    }

    @Test
    fun sample1star2() {
        Assertions.assertEquals(3263827, sample1.star2())
    }
}