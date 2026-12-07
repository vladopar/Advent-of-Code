package d6

import Day

class Day6 : Day(6) {

    override fun solve1() {
        val middle = graph[graph.size / 2][graph.first().size / 2]
        println(middle)
    }

    override fun solve2() {
        val positions = buildMap {
            graph.forEachIndexed { y, row ->
                row.forEachIndexed { x, id ->
                    put(id, x to y)
                }
            }
        }
        // correct coordinates
        val c1 = 47 to 30
        val c2 = 29 to 59
        val c3 = 56 to 35
        // netto coordinates from [0, 0]
        val n1 = positions.getValue("1")
        val n2 = positions.getValue("2")
        val n3 = positions.getValue("3")

        val correctOrientation = orientations.first { orientation ->
            orientation(n1 - n2) == c1 - c2 && orientation(n1 - n3) == c1 - c3
        }

        val shift = c1 - correctOrientation(n1)
        val result = correctOrientation(positions.getValue("2026")) + shift
        println(result)
    }

    private val parsed = parseNodes()
    private val graph = buildGraph(parsed)

    private val orientations: List<(Pair<Int, Int>) -> Pair<Int, Int>> = listOf(
        { (x, y) -> x to y },
        { (x, y) -> -x to y },
        { (x, y) -> x to -y },
        { (x, y) -> -x to -y },
        { (x, y) -> y to x },
        { (x, y) -> y to -x },
        { (x, y) -> -y to x },
        { (x, y) -> -y to -x },
    )

    private fun parseNodes(): Map<String, Set<String>> {
        val parsed = mutableMapOf<String, MutableSet<String>>()

        input.lineSequence().forEach { line ->
            val (point, rest) = line.split('-')
            val connections = rest.split(',')

            parsed.getOrPut(point) { mutableSetOf() }.addAll(connections)

            connections.forEach { connection ->
                parsed.getOrPut(connection) { mutableSetOf() }.add(point)
            }
        }

        return parsed
    }

    private fun buildGraph(parsed: Map<String, Set<String>>): List<List<String>> {
        val corner = parsed.keys.first { parsed.getValue(it).size == 2 }

        val firstRow = mutableListOf(corner)
        do {
            val next = parsed
                .getValue(firstRow.last())
                .first { it !in firstRow && parsed.getValue(it).size <= 3 }
            firstRow += next
        } while (parsed.getValue(next).size > 2)

        val rows = mutableListOf<List<String>>(firstRow)

        while (rows.size * firstRow.size < parsed.size) {
            val last = (rows.last() + rows.getOrNull(rows.lastIndex - 1).orEmpty()).toSet()
            val next = rows.last().map { cell ->
                parsed.getValue(cell).single { it !in last }
            }
            rows.add(next)
        }
        return rows
    }

    private operator fun Pair<Int, Int>.minus(other: Pair<Int, Int>): Pair<Int, Int> =
        first - other.first to second - other.second

    private operator fun Pair<Int, Int>.plus(other: Pair<Int, Int>): Pair<Int, Int> =
        first + other.first to second + other.second
}