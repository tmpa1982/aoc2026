package aoc.days

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class Day04Test {
    @Test
    fun minimumInstructions_samples() {
        val samples = listOf(
            "rgbrgbrgbr" to 3,
            "?rv" to 2,
            "o??v???y" to 5,
            "??bg?v??" to 4,
            "??b?????" to 1,
            "???" to 1,
        )
        for ([barCode, expected] in samples) {
            assertEquals(expected, Day04.minimumInstructions(barCode), barCode)
        }
    }

    @Test
    fun part1_samples() {
        val input = """
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
        """.trimIndent()
        assertEquals(16, Day04.part1(input))
    }

    @Test
    fun minimumInstructions_part2() {
        val input = "rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r"
        assertEquals(16, Day04.minimumInstructions(input))
    }

    @Test
    fun part2_samples() {
        val input = """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
        """.trimIndent()
        assertEquals(16, Day04.part2(input))
    }

    @Test
    fun `rejects an unknown character`() {
        assertFailsWith<IllegalArgumentException> { Day04.part1("rg?\nrXb") }
        assertFailsWith<IllegalArgumentException> { Day04.part2("rg?\nr b") }
    }
}
