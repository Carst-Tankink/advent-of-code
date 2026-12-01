package y2025.day8

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class PlaygroundTest {

    val sample = Playground("/y2025/day8/sample1")

    @Test
    fun sampleStar1() {
        assertEquals(40, sample.solution(sample.data, 10))
    }

    @Test
    fun sampleStar2() {
        assertEquals(25272, sample.star2())
    }
}