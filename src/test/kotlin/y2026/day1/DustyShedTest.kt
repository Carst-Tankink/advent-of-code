package y2026.day1

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import y2025.day1.SecretEntrance

class DustyShedTest {
        private val day1Folder = "/y2026/day1"

        private val sample1 = DustyShed("$day1Folder/sample1")

        @Test
        fun sampleStar1() {
            assertEquals(186276, sample1.star1())
        }

        @Test
        fun sampleStar2() {
                assertEquals(193050, sample1.star2())
        }

}