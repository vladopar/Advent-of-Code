package d9

import Day

class Day9 : Day(9) {

    override fun solve1() {
        val fixed = fixStep1(parsed)
        val cost = calculateCosts(fixed)
        println(cost)
    }

    override fun solve2() {
        // TODO
    }

    private val parsed = buildMap {
        input.lines()
            .flatMapIndexed { y, line ->
                line.mapIndexed { x, ch ->
                    put(Coordinates(y, x), ch)
                }
            }
    }

    private fun fixStep1(
        parsed: Map<Coordinates, Char>,
        onlyOnePossible: Boolean = true,
    ): MutableMap<Coordinates, Char> {
        val cache = parsed.toMutableMap()
        do {
            var changed = false
            cache.forEach { (coordinates, ch) ->
                val resolved = cache.resolve(coordinates, onlyOnePossible)
                if (resolved != ch) {
                    changed = true
                    cache.replace(coordinates, resolved)
                }
            }
        } while (changed)
        return cache
    }

    private fun MutableMap<Coordinates, Char>.resolve(
        coordinates: Coordinates,
        onlyOnePossible: Boolean = true,
    ): Char {
        val current = this.getOrElse(coordinates) { throw IllegalArgumentException() }
        if (current != '.') return current

        val possibilities = tiles.filterValues { directions ->
            Direction.entries.all { d ->
                val neighbour = this[coordinates.move(d)]
                if (d in directions) neighbour == '.' || neighbour.connects(d.opposite)
                else !neighbour.connects(d.opposite)
            }
        }.keys

        return (if (onlyOnePossible) possibilities.singleOrNull() else possibilities.firstOrNull()) ?: current
    }

    private data class Coordinates(val y: Int, val x: Int) {
        fun up(): Coordinates = this.copy(y = this.y - 1)
        fun down(): Coordinates = this.copy(y = this.y + 1)
        fun right(): Coordinates = this.copy(x = this.x + 1)
        fun left(): Coordinates = this.copy(x = this.x - 1)
    }

    private fun Coordinates.move(d: Direction): Coordinates = when (d) {
        Direction.UP -> up()
        Direction.DOWN -> down()
        Direction.LEFT -> left()
        Direction.RIGHT -> right()
    }

    private fun Char?.connects(d: Direction) = tiles[this]?.contains(d) == true

    private enum class Direction {
        UP, DOWN, LEFT, RIGHT;

        val opposite
            get() = when (this) {
                UP -> DOWN
                DOWN -> UP
                LEFT -> RIGHT
                RIGHT -> LEFT
            }
    }

    private val tiles = mapOf(
        '|' to setOf(Direction.UP, Direction.DOWN),
        '-' to setOf(Direction.LEFT, Direction.RIGHT),
        'F' to setOf(Direction.RIGHT, Direction.DOWN),
        '7' to setOf(Direction.LEFT, Direction.DOWN),
        'L' to setOf(Direction.UP, Direction.RIGHT),
        'J' to setOf(Direction.UP, Direction.LEFT),
    )

    private fun calculateCosts(board: MutableMap<Coordinates, Char>): Long =
        board.toList().sumOf { (coordinates, ch) ->
            val charCost = when (ch) {
                '|' -> 2
                '-' -> 3
                'F' -> 5
                '7' -> 7
                'L' -> 11
                'J' -> 13
                else -> 0
            }
            charCost * (1L + coordinates.y + coordinates.x * 1000)
        }
}