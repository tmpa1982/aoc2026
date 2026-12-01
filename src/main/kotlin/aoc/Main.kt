package aoc

import java.io.File
import kotlin.system.exitProcess
import kotlin.time.measureTimedValue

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
    val days = requested.ifEmpty { (1..25).filter { findDay(it) != null } }
    if (days.isEmpty()) usage("no days implemented yet")
    days.forEach(::runDay)
}

fun findDay(number: Int): Day? = try {
    Class.forName("aoc.days.Day%02d".format(number)).getField("INSTANCE").get(null) as Day
} catch (_: ClassNotFoundException) {
    null
}

private fun runDay(number: Int) {
    val day = findDay(number)
        ?: return System.err.println("Day $number: not implemented (expected object aoc.days.Day%02d)".format(number))
    val file = File("inputs/day%02d.txt".format(number))
    if (!file.exists()) {
        return System.err.println("Day $number: no input, save it to ${file.path} (https://adventofcode.com/2026/day/$number/input)")
    }
    val input = file.readText().trimEnd('\n')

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
