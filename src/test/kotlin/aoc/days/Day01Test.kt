package aoc.days

import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Test {
    // Paste the example from the puzzle description here.
    private val example = """
        a
        b
        c
    """.trimIndent()

    @Test
    fun part1() {
        // The expected value's type must match what part1 returns (e.g. 3 vs 3L).
        assertEquals(3, Day01.part1(example))
    }

    @Test
    fun part2() {
        assertEquals(null, Day01.part2(example))
    }
}
