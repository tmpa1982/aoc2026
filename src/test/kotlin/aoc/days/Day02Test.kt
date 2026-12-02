package aoc.days

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class Day02Test {
    @Test
    fun part1_sample1() {
        assertEquals(16, Day02.part1("obbvb"))
    }

    @Test
    fun part1_sample2() {
        assertEquals(11, Day02.part1("roygbv"))
    }

    @Test
    fun part1_sample3() {
        assertEquals(30, Day02.part1("vbgyor"))
    }

    @Test
    fun part1_sample4() {
        assertEquals(35, Day02.part1("vvvvvv"))
    }

    @Test
    fun part2_sample1() {
        assertEquals(32, Day02.part2("rybryb"))
    }

    @Test
    fun part2_sample2() {
        assertEquals(33, Day02.part2("vrvbvg"))
    }

    @Test
    fun part2_sample3() {
        assertEquals(55, Day02.part2("groovyyoyo"))
    }

    @Test
    fun part2_sample4() {
        assertEquals(103, Day02.part2("roygbvroygbvroygbv"))
    }

    @Test
    fun `rejects an unknown colour`() {
        assertFailsWith<IllegalArgumentException> { Day02.part1("royXgbv") }
        assertFailsWith<IllegalArgumentException> { Day02.part2("roy gbv") }
    }
}
