package fr.vcernuta.days

import fr.vcernuta.Environment

class Day4(environment: Environment) : Day(4, environment) {
	
	override fun part1(): Number {
		val input = readInput().split("\n").map { it.split("") }
		
		var result = 0
		for (line in parse(input)) {
			if (line.count { it == "@" } < 4) {
				result += 1
			}
		}
		
		return result
	}
	
	override fun part2(): Number {
		return 0
	}
	
	private fun parse(input: List<List<String>>): List<List<String>> {
		val list = mutableListOf<List<String>>()
		
		for (y in 0..<input.size) {
			for (x in 0..<input[0].size) {
				if (input[y][x] != "@") {
					continue
				}
				
				val elements = mutableListOf<String>()
				input.getOrNull(y - 1)?.getOrNull(x - 1)?.let { elements.add(it) }
				input.getOrNull(y - 1)?.getOrNull(x)?.let { elements.add(it) }
				input.getOrNull(y - 1)?.getOrNull(x + 1)?.let { elements.add(it) }
				input.getOrNull(y)?.getOrNull(x - 1)?.let { elements.add(it) }
				input.getOrNull(y)?.getOrNull(x + 1)?.let { elements.add(it) }
				input.getOrNull(y + 1)?.getOrNull(x - 1)?.let { elements.add(it) }
				input.getOrNull(y + 1)?.getOrNull(x)?.let { elements.add(it) }
				input.getOrNull(y + 1)?.getOrNull(x + 1)?.let { elements.add(it) }
				
				list.add(elements)
			}
		}
		
		return list
	}
	
}
