package aoc.days

import kotlin.test.Test
import kotlin.test.assertEquals

class Day05Test {
    @Test
    fun part1_sample() {
        val input = "[9] [*9] [/2] [1->9] [oct] [bksp]"
        assertEquals(4268, Day05.part1(input))
    }

    @Test
    fun part2_sample() {
        val input = "[9] [*9] [/2] [1->9] [oct] [bksp]"
        assertEquals(35332647, Day05.part2(input))
    }
}
