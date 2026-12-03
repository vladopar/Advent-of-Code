package d3

import Day

class Day3 : Day(3) {

    override fun solve1() {
        val count = trees.sumOf { (y, x) ->
            trees.count { (otherY, otherX) ->
                val size = otherX - x
                y == otherY && size > 0 && isTree(y + size, x) && isTree(y + size, otherX)
            }
        }

        println(count)
    }

    override fun solve2() {
        val count = trees.sumOf { (y, x) ->
            trees.count { (otherY, otherX) ->
                val dy = otherY - y
                val dx = otherX - x
                dy >= 0 && dx > 0 && isTree(y + dx, x - dy) && isTree(y + dx + dy, x - dy + dx)
            }
        }

        println(count)
    }

    private val mapped = mapInput(input)
    private val trees = getTrees(mapped)

    private fun mapInput(input: String): List<List<Char>> {
        return input.lines().map { line ->
            line.toList()
        }
    }

    private fun getTrees(mapped: List<List<Char>>): List<Pair<Int, Int>> {
        return mapped.flatMapIndexed { y, line ->
            line.indices.filter { line[it].isTree() }.map { x -> y to x }
        }
    }

    private fun List<List<Char>>.getCharOrNull(y: Int, x: Int): Char? = getOrNull(y)?.getOrNull(x)
    private fun isTree(y: Int, x: Int) = mapped.getCharOrNull(y, x)?.isTree() == true
    private fun Char.isTree() = this == '#'
}