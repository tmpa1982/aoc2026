package aoc.days

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class Day01Test {
    // Not the puzzle's own example: a small input whose answers are easy to check by hand.
    // Counts: 2 x4, 3 x3, 5 x3, 7 x2, 11 x1, 13 x1.
    private val example = listOf(3, 2, 11, 5, 2, 7, 3, 13, 5, 2, 7, 3, 5, 2).joinToString("\n")

    @Test
    fun part1() {
        // The three most frequent numbers are 2, 3 and 5.
        assertEquals(2L * 3 * 5, Day01.part1(example))
    }

    @Test
    fun part2() {
        // The three least frequent numbers are 11, 13 and 7.
        assertEquals(11L * 13 * 7, Day01.part2(example))
    }

    @Test
    fun `product does not overflow Int`() {
        val big = listOf(1000, 1000, 1000, 2000, 2000, 3000).joinToString("\n")
        assertEquals(6_000_000_000L, Day01.part1(big))
    }

    @Test
    fun `rejects a tie for third place`() {
        // 1 is most frequent, then 2, 3 and 4 all tie for second.
        val tied = listOf(1, 1, 2, 3, 4).joinToString("\n")
        assertFailsWith<IllegalArgumentException> { Day01.part1(tied) }
    }

    @Test
    fun `rejects fewer than three distinct numbers`() {
        assertFailsWith<IllegalArgumentException> { Day01.part1("1\n1\n2") }
    }

    @Test
    fun `rejects a line that is not a number`() {
        assertFailsWith<NumberFormatException> { Day01.part1("$example\n 4") }
    }
}
