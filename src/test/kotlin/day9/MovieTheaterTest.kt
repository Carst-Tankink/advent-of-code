package day9

import y2025.day9.MovieTheater
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class MovieTheaterTest {
    private val sample1 = MovieTheater("/day9/sample1")

    @Test
    fun sample1star1() {
        assertEquals(50, sample1.star1())
    }
}