package d5

import Day

class Day5 : Day(5) {

    override fun solve1() {
        var states = setOf("0")
        repeat(3) {
            states = states.flatMap { s -> buttons.map { it(s) } }.toSet()
        }
        println(states.sumOf { it.toInt() })
    }

    override fun solve2() {
        var states = setOf("0")
        while(true) {
            val next = states.flatMap { s -> buttons.mapNotNull { b -> guardedButton(s, b) } }.toSet()
            if (next == states) break
            states = next
        }
        println(states.sumOf { it.toInt() })
    }

    private val buttons: List<(String) -> String> = input
        .split(" ")
        .map { it.substring(1, it.lastIndex).toButton() }

    private fun String.toButton(): (String) -> String {
        val n = drop(1).toIntOrNull()
        return when {
            startsWith("b") -> { s -> s.dropLast(1).ifEmpty { "0" } }
            startsWith("o") -> { s -> s.toInt().toString(8) }
            startsWith("*") -> { s -> s.toInt().times(n!!).toString() }
            startsWith("/") -> { s -> s.toInt().floorDiv(n!!).toString() }
            length == 1 -> { s -> if (s == "0") this else s + this }
            else -> { s -> s.replace(first(), last()) }
        }
    }

    private fun guardedButton(input: String, button: (String) -> String): String? {
        val processed = button(input)
        return if (processed.length <= 4) processed else null
    }
}