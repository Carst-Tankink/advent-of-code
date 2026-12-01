package y2025.day7

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class LaboratoriesTest {
    private val sample1 = Laboratories("/y2025/day7/sample1")

    @Test
    fun sample1star1() {
        Assertions.assertEquals(21, sample1.star1())
    }
    
    @Test
    fun sample1star2() {
        Assertions.assertEquals(40, sample1.star2())
    }
}