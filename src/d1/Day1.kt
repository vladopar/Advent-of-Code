package d1

import Day

class Day1 : Day(1) {

    override fun solve1() {
        val result = map
            .take(3)
            .fold(1) { acc, value -> acc * value.key }

        println(result)
    }

    override fun solve2() {
        val result = map
            .takeLast(3)
            .fold(1) { acc, value -> acc * value.key }

        println(result)
    }

    private val map = getSortedEntries(input)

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