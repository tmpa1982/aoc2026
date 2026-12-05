package aoc

fun String.linesOf(allowed: String): List<String> {
    val lines = lines()
    for ([index, line] in lines.withIndex()) {
        val unknown = line.firstOrNull { it !in allowed }
        require(unknown == null) { "'$unknown' in line ${index + 1} is not one of \"$allowed\"" }
    }
    return lines
}
