package fr.vcernuta.days

import fr.vcernuta.Environment
import fr.vcernuta.utills.Range

class Day5(environment: Environment) : Day(5, environment) {
	
	override fun part1(): Number {
		val (ranges, ids) = createInput()
		
		var fresh = 0
		for (id in ids) {
			var valid = false;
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
		val (ranges, ids) = createInput()
		
		val validRanges = mutableListOf<Range>()
		
		for (id in ids) {
			for (range in ranges) {
				if (id >= range.left && id <= range.right) {
					validRanges.add(range)
				}
			}
		}
		
		val validIds = mutableSetOf<Long>()
		for (range in validRanges) {
			for (id in range.left..range.right) {
				validIds.add(id)
			}
		}
		
		return validIds.size
	}
	
	private fun createInput(): Pair<List<Range>, List<Long>> {
		val input = readInput()
		val (rawRanges, rawIds) = input.split("\n\n")
		
		val ranges = rawRanges.split("\n").map {
			val (left, right) = it.split("-")
			Range(left.toLong(), right.toLong())
		}
		
		val ids = rawIds.split("\n").map { it.toLong() }
		
		return Pair(ranges, ids)
	}
	
}
