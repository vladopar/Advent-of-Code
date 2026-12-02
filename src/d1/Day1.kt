package d1

import Day

class Day1 : Day() {
    override val day = 1

    override fun solveInternal1(input: String) {
        val map = getSortedEntries(input)

        val result = map
            .take(3)
            .fold(1) { acc, value -> acc * value.key }

        println(result)
    }

    override fun solveInternal2(input: String) {
        val map = getSortedEntries(input)

        val result = map
            .takeLast(3)
            .fold(1) { acc, value -> acc * value.key }

        println(result)
    }

    private fun getSortedEntries(input: String): List<Map.Entry<Int, Int>> {
        val mapped = input
            .split("\n")
            .map { it.toInt() }

        val map = mapped
            .groupingBy { it }
            .eachCount()

        return map.entries.sortedByDescending { it.value }
    }
}