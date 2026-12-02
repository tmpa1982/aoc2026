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
    override fun part1(input: String) = solve(input)
}

private fun solve(input: String): Int {
    val digits = toDigit(input)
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
    return input.mapNotNull { codeMap[it] }
}
