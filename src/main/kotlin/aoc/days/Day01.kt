package aoc.days

import aoc.Day

object Day01 : Day {
    override fun part1(input: String) = solve(input, leastFrequent = false)

    override fun part2(input: String) = solve(input, leastFrequent = true)
}

private fun solve(input: String, leastFrequent: Boolean): Int {
    val entries = input.lines()
        .map { line -> line.toInt() }
        .groupingBy { it }
        .eachCount()
        .entries

    val sortedEntries = if (leastFrequent) entries.sortedBy { it.value } else entries.sortedByDescending { it.value }

    // The sort is stable, so a tie between 3rd and 4th place would silently go to whichever number came first.
    require(sortedEntries.size >= 3) { "need at least 3 distinct numbers, got ${sortedEntries.size}" }
    require(sortedEntries.size == 3 || sortedEntries[2].value != sortedEntries[3].value) {
        "ambiguous: ${sortedEntries[2].key} and ${sortedEntries[3].key} both appear ${sortedEntries[2].value} times"
    }

    return sortedEntries
        .take(3)
        .map { it.key }
        .reduce { acc, i -> acc * i }
}
