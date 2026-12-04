package d4

import Day

class Day4 : Day(4) {

    override fun solve1() {
        val count = barcodes.sumOf { barcode ->
            verifyBarcode(barcode)
        }
        println(count)
    }

    override fun solve2() {
        val sanitized = barcodes.joinToString("")
        val count = verifyBarcode(sanitized)
        println(count)
    }

    private val barcodes = input.lines()

    private fun Char.matches(other: Char): Boolean = this == '?' || other == '?' || this == other

    private fun verifyBarcode(barcode: String): Int = (1..barcode.length).first { chunkLength ->
        val chunks = barcode.chunked(chunkLength)
        val instruction = chunks.first().toMutableList()
        chunks.forEach { chunk ->
            chunk.forEachIndexed { index, ch ->
                val instructionCh = instruction[index]
                if (!ch.matches(instructionCh)) return@first false
                if (instructionCh == '?') instruction[index] = ch
            }
        }
        true
    }
}