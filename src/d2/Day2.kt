package d2

import Day

class Day2 : Day() {
    override val day = 2

    private val distances = getTransitionDistances()

    override fun solveInternal1(input: String) {
        var current = PATTERN.first()
        var steps = 0

        for (step in input) {
            steps += distances.distanceBetweenChars(from = current, to = step) ?: 0
            current = step
        }

        println(steps)
    }

    override fun solveInternal2(input: String) {
        var remainingInstructions = StringBuilder(input)
        var current = PATTERN.first()
        var steps = 0

        while (remainingInstructions.isNotEmpty()) {
            val next = distances.charsSortedByDistanceDescending(current)
                .first { it in remainingInstructions }

            remainingInstructions.deleteAt(remainingInstructions.indexOf(next))
            steps += distances.distanceBetweenChars(from = current, to = next) ?: 0
            current = next
        }

        println(steps)
    }

    private fun getTransitionDistances(): List<Triple<Char, Char, Int>> {
        return PATTERN.flatMapIndexed { indexFrom, from ->
            PATTERN.mapIndexed { indexTo, to ->
                Triple(from, to, distanceBetweenIndices(indexFrom, indexTo))
            }
        }
    }

    private fun distanceBetweenIndices(from: Int, to: Int): Int =
        (to - from - 1).mod(PATTERN.length) + 1

    private fun List<Triple<Char, Char, Int>>.distanceBetweenChars(from: Char, to: Char): Int? =
        find { it.first == from && it.second == to }?.third

    private fun List<Triple<Char, Char, Int>>.charsSortedByDistanceDescending(from: Char): List<Char> {
        val fromIndex = PATTERN.indexOf(from)

        return PATTERN.indices
            .sortedByDescending { distanceBetweenIndices(fromIndex, it) }
            .map { PATTERN[it] }
    }
}

private const val PATTERN = "roygbv"
