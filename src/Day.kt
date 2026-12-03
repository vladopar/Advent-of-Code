import java.io.File

abstract class Day(val day: Int) {
    var input: String = ""
    abstract fun solve1()
    abstract fun solve2()

    init {
        input = readInput()
    }

    private fun readInput(): String {
        return File("src/d$day/input").readText()
    }
}