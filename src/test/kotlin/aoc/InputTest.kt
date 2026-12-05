package aoc

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class InputTest {
    @Test
    fun `splits allowed characters into lines`() {
        assertEquals(listOf("#.", ".#"), "#.\n.#".linesOf("#."))
    }

    @Test
    fun `rejects a character that is not allowed and names its line`() {
        val error = assertFailsWith<IllegalArgumentException> { "#.\n.X".linesOf("#.") }
        assertEquals("'X' in line 2 is not one of \"#.\"", error.message)
    }
}
