import java.io.File

abstract class Day {
    abstract val day: Int
    abstract fun solveInternal1(input: String)
    abstract fun solveInternal2(input: String)

    fun getInput(): String {
        return File("src/d$day/input").readText()
    }

    fun getTestInput(): String {
        return File("src/d$day/test_input").readText()
    }

    fun solveTest1() {
        solveInternal1(getTestInput())
    }

    fun solve1() {
        solveInternal1(getInput())
    }

    fun solveTest2() {
        solveInternal2(getTestInput())
    }

    fun solve2() {
        solveInternal2(getInput())
    }
}