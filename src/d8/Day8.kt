package d8

import Day
import kotlin.math.ceil
import kotlin.math.sqrt

class Day8 : Day(8) {

    override fun solve1() {
        val password = solve(passwordStart)
        println(password)
    }

    override fun solve2() {
        val offset = 100_000_000_000_000
        val start = passwordStart + offset
        val password = solve(start)
        println(password)
    }

    private val seed = input.lines()[0].takeLastWhile { it.isLetter() }
    private val passwordStart = input.lines()[1].takeLastWhile { it.isDigit() }.toLong()
    private val passwordLength = input.lines()[2].takeLastWhile { it.isDigit() }.toLong()

    private fun appendTimes(minimumLength: Long): Long {
        // n * (n+1) / 2 = sumOf(1..n) >= start
        // n^2 + n - 2 * start >= 0
        // D=1^2 - 4 * 1 * (-2 * start) = 1 + 8 * start
        // x1 = (-b + sqrt(D))/2a
        // x2 = (-b - sqrt(D))/2a
        // n1 = (-1 + sqrt(1 + 8 * start))/2
        // n2 = (-1 - sqrt(1 + 8 * start))/2 -> negative = scrap it
        val target = minimumLength - seed.length
        val n = (sqrt(1.0 + 8.0 * target) - 1) / 2
        return ceil(n).toLong()
    }

    private fun hashedLength(iterations: Long): Long = iterations * (iterations + 1) / 2 + seed.length

    private fun findCharForIndex(index: Long): Char {
        if (index < seed.length) return seed[index.toInt()]
        val appendTimes = appendTimes(index + 1)
        val hashedLength = hashedLength(appendTimes)

        return findCharForIndex(appendTimes - 2 + hashedLength - index)
    }

    private fun solve(passwordStartPosition: Long): String {
        val end = passwordStartPosition + passwordLength

        return (passwordStartPosition..<end)
            .map { findCharForIndex(it - 1) }
            .joinToString(separator = "")
    }
}