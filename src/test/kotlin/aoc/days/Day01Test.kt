package aoc.days

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class Day01Test {
    private val sample = listOf(3, 2, 11, 5, 2, 7, 3, 13, 5, 2, 7, 3, 5, 2).joinToString("\n")

    @Test
    fun part1_sample() {
        assertEquals(2L * 3 * 5, Day01.part1(sample))
    }

    @Test
    fun part2_sample() {
        assertEquals(11L * 13 * 7, Day01.part2(sample))
    }

    @Test
    fun `product does not overflow Int`() {
        val big = listOf(1000, 1000, 1000, 2000, 2000, 3000).joinToString("\n")
        assertEquals(6_000_000_000L, Day01.part1(big))
    }

    @Test
    fun `rejects a tie for third place`() {
        val tied = listOf(1, 1, 2, 3, 4).joinToString("\n")
        assertFailsWith<IllegalArgumentException> { Day01.part1(tied) }
    }

    @Test
    fun `rejects fewer than three distinct numbers`() {
        assertFailsWith<IllegalArgumentException> { Day01.part1("1\n1\n2") }
    }

    @Test
    fun `rejects a line that is not a number`() {
        assertFailsWith<NumberFormatException> { Day01.part1("$sample\n 4") }
    }
}
