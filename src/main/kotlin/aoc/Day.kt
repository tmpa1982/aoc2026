package aoc

/**
 * One puzzle day. Implement it as `object DayNN : Day` in package `aoc.days`
 * and [Main][main] finds it by name.
 *
 * Answers are `Any?` so a part can return Int, Long or String; `null` means "not solved yet".
 */
interface Day {
    fun part1(input: String): Any?
    fun part2(input: String): Any? = null
}
