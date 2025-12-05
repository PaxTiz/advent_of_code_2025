package fr.vcernuta.days

import fr.vcernuta.Environment

class Day3(environment: Environment) : Day(3, environment) {
	
	override fun part1(): Number {
		val banks = readBanks()
		
		return banks.fold(0L) { current, bank ->
			current + createRanges(bank, 2)
		}
	}
	
	override fun part2(): Number {
		val banks = readBanks()
		
		return banks.fold(0L) { current, bank ->
			current + createRanges(bank, 12)
		}
	}
	
	private fun readBanks(): List<List<Long>> {
		return readInput()
			.split("\n")
			.map {
				it.map { v -> v.toString().toLong() }
			}
	}
	
	private fun createRanges(elements: List<Long>, size: Int): Long {
		var str = ""
		
		var startIndex = 0
		for (index in size - 1 downTo 0) {
			val end = elements.size - index
			val currentElements = elements.subList(startIndex, end)
			val element = currentElements.max()
			
			startIndex += currentElements.indexOf(element) + 1
			str += element
		}
		
		return str.toLong()
	}
	
}
