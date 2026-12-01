package aoc.days

import aoc.Day

object Day01 : Day {
    override fun part1(input: String) = solveDay1(input)

    override fun part2(input: String): Any? = null
}

fun solveDay1(input: String) = input.lines()
    .mapNotNull { line -> line.toIntOrNull() }
    .groupingBy { it }
    .eachCount()
    .entries
    .sortedByDescending { it.value }
    .take(3)
    .map { it.key }
    .reduce { acc, i -> acc * i }
