package aoc.days

import aoc.Day

object Day01 : Day {
    override fun part1(input: String) = solve(input, false)

    override fun part2(input: String) = solve(input, true)
}

private fun solve(input: String, ascending: Boolean): Int {
    val entries = input.lines()
        .mapNotNull { line -> line.toIntOrNull() }
        .groupingBy { it }
        .eachCount()
        .entries

    val sortedEntries = if (ascending) entries.sortedBy { it.value } else entries.sortedByDescending { it.value }

    return sortedEntries
        .take(3)
        .map { it.key }
        .reduce { acc, i -> acc * i }
}
