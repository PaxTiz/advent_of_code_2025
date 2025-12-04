package fr.vcernuta.days

import fr.vcernuta.Environment

class Day3(environment: Environment) : Day(3, environment) {
	
	override fun part1(): Number {
		val banks = readBanks()
		
		var total = 0L
		for (bank in banks) {
			var maximumJoltage = 0L
			val ranges = createRanges(bank, 2)
			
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
		val banks = readBanks()
		
		var total = 0L
		for (bank in banks) {
			var maximumJoltage = 0L
			val ranges = createRanges(bank, 12)
			
			for (range in ranges) {
				if (range > maximumJoltage) {
					maximumJoltage = range
				}
			}
			
			total += maximumJoltage
		}
		
		return total
	}
	
	private fun readBanks(): List<List<Long>> {
		return readInput()
			.split("\n")
			.map {
				it.map { v -> v.toString().toLong() }
			}
	}
	
	private fun createRanges(elements: List<Long>, size: Int): Set<Long> {
		val result = mutableSetOf<Long>()
		
		fun backtrack(start: Int, current: MutableList<Long>) {
			if (current.size == size) {
				result.add(current.joinToString("").toLong())
				return
			}
			for (i in start until elements.size) {
				current.add(elements[i])
				backtrack(i + 1, current)
				current.removeAt(current.size - 1)
			}
		}
		
		backtrack(0, mutableListOf())
		
		return result
	}
	
}
