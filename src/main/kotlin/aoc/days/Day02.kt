package aoc.days

import aoc.Day

object Day02 : Day {
    private val codeMap = mapOf(
        'r' to 0,
        'o' to 1,
        'y' to 2,
        'g' to 3,
        'b' to 4,
        'v' to 5,
    )

    override fun part1(input: String) = solve(toDigits(input))

    override fun part2(input: String) =
        solve(toDigits(input).sortedByDescending { if (it == 0) codeMap.size else it })

    private fun solve(digits: List<Int>): Int {
        var distance = 0
        var position = 0
        for (digit in digits) {
            distance += (digit - position - 1).mod(codeMap.size) + 1
            position = digit
        }
        return distance
    }

    private fun toDigits(input: String): List<Int> {
        return input.map { requireNotNull(codeMap[it]) { "not a colour: '$it'" } }
    }
}
