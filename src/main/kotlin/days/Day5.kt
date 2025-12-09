package fr.vcernuta.days

import fr.vcernuta.Environment
import fr.vcernuta.Helpers

class Day5(environment: Environment) : Day(5, environment) {

	override fun part1(): Number {
		val (ranges, ids) = createInput()

		var fresh = 0
		for (id in ids) {
			var valid = false
			for (range in ranges) {
				if (id >= range.left && id <= range.right) {
					valid = true
					break
				}
			}

			if (valid) {
				fresh += 1
			}
		}

        return fresh
	}

    override fun part2(): Number {
		// Expected Result = 345995423801866

        val (ranges, ids) = createInput()

        val validRanges = mutableSetOf<Helpers>()
		for (id in ids) {
			for (range in ranges) {
				if (id >= range.left && id <= range.right) {
					validRanges.add(range)
				}
			}
		}

        val sortedRanges = validRanges.sortedWith { a, b ->
			if (a.left < b.left) {
				-1
			} else if (a.left > b.left) {
				1
			} else {
				if (a.right < b.right) {
					-1
				} else {
					1
				}
			}
		}

        var total = 0L
		var lastElement: Long? = null
		for (range in sortedRanges) {
			if (lastElement == null) {
				total += (range.right - range.left + 1)
			} else {
				val left = if (lastElement + 1 > range.left) {
					lastElement
				} else {
					range.left
				}
				val right = range.right

                total += (right - left + 1)
			}

            lastElement = range.right
		}

        return total
	}

    private fun createInput(): Pair<List<Helpers>, List<Long>> {
		val input = readInput()
		val (rawRanges, rawIds) = input.split("\n\n")

        val ranges = rawRanges.split("\n").map {
			val (left, right) = it.split("-")
            Helpers(left.toLong(), right.toLong())
		}

        val ids = rawIds.split("\n").map { it.toLong() }

        return Pair(ranges, ids)
	}

}
