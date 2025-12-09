package fr.vcernuta.days

import fr.vcernuta.Environment
import fr.vcernuta.Helpers

class Day2(environment: Environment) : Day(2, environment) {

	override fun part1(): Number {
		val ranges = readRanges()

		var invalid = 0L
		for (range in ranges) {
			for (id in range.left..range.right) {
				val idStr = id.toString()

                if (idStr.length % 2 != 0) {
					continue
				}

                val middle = idStr.length / 2
				if (idStr.take(middle) == idStr.substring(middle)) {
					invalid += id
				}
			}
		}

        return invalid
	}

    override fun part2(): Number {
		val ranges = readRanges()

        var invalid = 0L
		for (range in ranges) {
			for (id in range.left..range.right) {
				val idStr = id.toString()

                var isOnlyRepeatingPatterns = false
				for (size in 1..idStr.length / 2) {
					val chunks = idStr.chunked(size)

                    val base = chunks.first();
					var areAllChunksEquals = true
					for (element in chunks) {
						if (element != base) {
							areAllChunksEquals = false
							break
						}
					}

                    if (areAllChunksEquals) {
						isOnlyRepeatingPatterns = true
						break
					}
				}

                if (isOnlyRepeatingPatterns) {
					invalid += id
				}
			}
		}

        return invalid
	}

    private fun readRanges(): List<Helpers> = readInput().split(",").map {
		val parts = it.split("-")
        Helpers(
			left = parts.first().toLong(),
			right = parts.last().toLong()
		)
	}

}
