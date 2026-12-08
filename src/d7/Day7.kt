package d7

import Day
import kotlin.math.abs
import kotlin.math.roundToLong

class Day7 : Day(7) {

    override fun solve1() {
        "SHOVEL".coordinates()
    }

    override fun solve2() {
        "X".coordinates()
    }

    private fun String.coordinates() {
        println("${xSolved[this]},${ySolved[this]}")
    }

    private val equations: List<Pair<Expression, Expression>> = input.lines().map { line ->
        val (name, rest) = line.split(" is ")
        val k = Expression.unknown(name)
        when {
            rest.startsWith("at") -> {
                val (x, y) = rest.removePrefix("at ").toPoint()
                k - x to k - y
            }

            rest.startsWith("between ") -> {
                val (a, b) = rest.removePrefix("between ").split(" and ").map(Expression::unknown)
                val eq = k * 2.0 - a - b
                eq to eq
            }

            else -> {
                val (offset, from) = rest.split(" from ")
                val (dx, dy) = offset.toPoint()
                val f = Expression.unknown(from)
                k - f - dx to k - f - dy
            }
        }
    }

    private data class Expression(val terms: Map<String, Double>, val const: Double = 0.0) {
        val isConstant get() = terms.isEmpty()

        operator fun plus(other: Expression) = Expression(
            (terms.keys + other.terms.keys)
                .associateWith { (terms[it] ?: 0.0) + (other.terms[it] ?: 0.0) }
                .filterValues { abs(it) > 1e-9 },
            const + other.const,
        )

        operator fun minus(other: Expression) = this + other * -1.0
        operator fun minus(n: Int) = Expression(terms, const - n)
        operator fun times(k: Double) = Expression(terms.mapValues { it.value * k }, const * k)

        fun replace(name: String, value: Expression): Expression {
            val k = terms[name] ?: return this
            return Expression(terms - name, const) + value * k
        }

        companion object {
            fun unknown(name: String) = Expression(mapOf(name to 1.0))
        }
    }

    private typealias Point = Pair<Int, Int>

    private fun String.toPoint(): Point {
        val (x, y) = this.split(",").map(String::toInt)
        return Point(x, y)
    }


    private val xSolved = solveAxis(equations.map { it.first })
    private val ySolved = solveAxis(equations.map { it.second })

    private fun solveAxis(expressions: List<Expression>): Map<String, Long> {
        val known = mutableMapOf<String, Expression>()
        for (raw in expressions) {
            val zero = known.entries.fold(raw) { e, (n, value) -> e.replace(n, value) }
            val (u, c) = zero.terms.entries.firstOrNull() ?: continue
            val value = (zero - Expression.unknown(u) * c) * (-1.0 / c)
            known.replaceAll { _, expression -> expression.replace(u, value) }
            known[u] = value
        }
        return known.filterValues { it.isConstant }.mapValues { it.value.const.roundToLong() }
    }
}