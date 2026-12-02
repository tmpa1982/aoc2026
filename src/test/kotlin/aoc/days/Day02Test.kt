package aoc.days

import kotlin.test.Test
import kotlin.test.assertEquals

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
}
