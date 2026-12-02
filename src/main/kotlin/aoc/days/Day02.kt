package aoc.days

import aoc.Day

private val codeMap = mapOf(
    'r' to 0,
    'o' to 1,
    'y' to 2,
    'g' to 3,
    'b' to 4,
    'v' to 5,
)

object Day02 : Day {
    override fun part1(input: String) = solve1(input)

    override fun part2(input: String) = solve2(input)
}

private fun solve1(input: String): Int {
    val digits = toDigit(input)
    return solve(digits)
}

private fun solve2(input: String): Int {
    // The longest order. Each step is at most a full turn, short of one by how far back the next
    // colour sits. Counting red as the top, going downwards falls short only by the distance from
    // red back to the lowest colour used, and every order has to go back that far to reach it.
    val digits = toDigit(input)
        .sortedByDescending { if (it == 0) codeMap.size else it }
    return solve(digits)
}

private fun solve(digits: List<Int>): Int {
    var distance = 0
    var position = 0
    for (digit in digits) {
        val deltaDistance = if (position == digit) {
            codeMap.size
        } else if (position < digit) {
            digit - position
        } else {
            codeMap.size - position + digit
        }
        distance += deltaDistance
        position = digit
    }
    return distance
}

private fun toDigit(input: String): List<Int> {
    return input.map { requireNotNull(codeMap[it]) { "not a colour: '$it'" } }
}
