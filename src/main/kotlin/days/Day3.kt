package fr.vcernuta.days

import fr.vcernuta.Environment

class Day3(environment: Environment) : Day(3, environment) {
	
	override fun part1(): Number {
		val banks = readBanks()
		
		var total = 0
		for (bank in banks) {
			var maximumJoltage = 0
			val ranges = createRanges(bank)
			
			for (range in ranges) {
				if (range > maximumJoltage) {
					maximumJoltage = range
				}
			}
			
			total += maximumJoltage
		}
		
		return total
	}
	
	override fun part2(): Number {
		return 0
	}
	
	private fun readBanks(): List<List<Int>> {
		return readInput()
			.split("\n")
			.map {
				it.map { v -> v.toString().toInt() }
			}
	}
	
	private fun createRanges(elements: List<Int>): Set<Int> {
		val ranges = mutableSetOf<Int>()
		
		for (index in 0..<elements.size) {
			for (nextIndex in index + 1..<elements.size) {
				ranges.add("${elements[index]}${elements[nextIndex]}".toInt())
			}
		}
		
		return ranges
	}
	
}
