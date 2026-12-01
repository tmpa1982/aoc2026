package aoc

import java.io.File
import kotlin.system.exitProcess
import kotlin.time.measureTimedValue

/** Advent of Code has had 12 puzzles a year since 2025. */
private const val LAST_DAY = 12

/**
 * Usage:
 *   ./gradlew run                 runs every implemented day
 *   ./gradlew run --args="3"      runs day 3
 *   ./gradlew run --args="3 4"    runs days 3 and 4
 *
 * Input for day N is read from inputs/dayNN.txt.
 */
fun main(args: Array<String>) {
    val requested = args.map { it.toIntOrNull() ?: usage("not a day number: $it") }
    val days = if (requested.isEmpty()) {
        (1..LAST_DAY).associateWith(::findDay).filterValues { it != null }
    } else {
        requested.associateWith(::findDay)
    }
    if (days.isEmpty()) usage("no days implemented yet")
    for ((number, day) in days) runDay(number, day)
}

fun findDay(number: Int): Day? {
    val name = "Day%02d".format(number)
    val cls = try {
        Class.forName("aoc.days.$name")
    } catch (_: ClassNotFoundException) {
        return null
    }
    // A Kotlin `object` exposes its instance as a static INSTANCE field; a `class` has none.
    val instance = try {
        cls.getField("INSTANCE").get(null)
    } catch (_: NoSuchFieldException) {
        null
    }
    return instance as? Day ?: fail("aoc.days.$name must be declared as `object $name : Day`")
}

private fun runDay(number: Int, day: Day?) {
    if (day == null) {
        return System.err.println("Day $number: not implemented (expected object aoc.days.Day%02d)".format(number))
    }
    val file = File("inputs/day%02d.txt".format(number))
    if (!file.exists()) {
        return System.err.println("Day $number: no input, save it to ${file.path} (https://adventofcode.com/2026/day/$number/input)")
    }
    val input = file.readText().trimEnd('\r', '\n')

    println("Day $number")
    for ((part, solve) in listOf(1 to day::part1, 2 to day::part2)) {
        val (answer, time) = measureTimedValue { solve(input) }
        println("  Part $part: ${answer ?: "-"}  ($time)")
    }
}

private fun usage(message: String): Nothing {
    System.err.println("error: $message")
    System.err.println("usage: ./gradlew run [--args=\"<day> [<day> ...]\"]")
    exitProcess(1)
}

private fun fail(message: String): Nothing {
    System.err.println("error: $message")
    exitProcess(1)
}
