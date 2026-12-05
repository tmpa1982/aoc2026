package aoc.days

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class Day02Test {
    @Test
    fun part1_samples() {
        val samples = listOf(
            "obbvb" to 16,
            "roygbv" to 11,
            "vbgyor" to 30,
            "vvvvvv" to 35,
        )
        for ([input, expected] in samples) {
            assertEquals(expected, Day02.part1(input), input)
        }
    }

    @Test
    fun part2_samples() {
        val samples = listOf(
            "rybryb" to 32,
            "vrvbvg" to 33,
            "groovyyoyo" to 55,
            "roygbvroygbvroygbv" to 103,
        )
        for ([input, expected] in samples) {
            assertEquals(expected, Day02.part2(input), input)
        }
    }

    @Test
    fun `rejects an unknown colour`() {
        assertFailsWith<IllegalArgumentException> { Day02.part1("royXgbv") }
        assertFailsWith<IllegalArgumentException> { Day02.part2("roy gbv") }
    }
}
