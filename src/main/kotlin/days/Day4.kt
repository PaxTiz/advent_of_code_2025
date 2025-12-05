package fr.vcernuta.days

import fr.vcernuta.Environment

enum class State { Empty, Paper }
data class GridItem(val x: Int, val y: Int, val state: State)

class Day4(environment: Environment) : Day(4, environment) {
	
	override fun part1(): Number {
		val input = readInput().split("\n").map { it.split("") }
		val grid = createGrid(input)
		
		var result = 0
		for (line in parse(grid)) {
			if (line.count { it.state == State.Paper } < 4) {
				result += 1
			}
		}
		
		return result
	}
	
	override fun part2(): Number {
		return 0
	}
	
	private fun createGrid(input: List<List<String>>): List<List<GridItem>> {
		val list = mutableListOf<List<GridItem>>()
		
		for (y in 0..<input.size) {
			val inner = mutableListOf<GridItem>()
			
			for (x in 0..<input[0].size) {
				inner.add(
					GridItem(
						x = x,
						y = y,
						state = if (input[y][x] == "@") State.Paper else State.Empty
					)
				)
			}
			
			list.add(inner)
		}
		
		return list
	}
	
	private fun parse(input: List<List<GridItem>>): List<List<GridItem>> {
		val list = mutableListOf<List<GridItem>>()
		
		for (line in input) {
			for (element in line) {
				if (element.state != State.Paper) {
					continue
				}
				
				val elements = mutableListOf<GridItem>()
				input.getOrNull(element.y - 1)?.getOrNull(element.x - 1)?.let { elements.add(it) }
				input.getOrNull(element.y - 1)?.getOrNull(element.x)?.let { elements.add(it) }
				input.getOrNull(element.y - 1)?.getOrNull(element.x + 1)?.let { elements.add(it) }
				input.getOrNull(element.y)?.getOrNull(element.x - 1)?.let { elements.add(it) }
				input.getOrNull(element.y)?.getOrNull(element.x + 1)?.let { elements.add(it) }
				input.getOrNull(element.y + 1)?.getOrNull(element.x - 1)?.let { elements.add(it) }
				input.getOrNull(element.y + 1)?.getOrNull(element.x)?.let { elements.add(it) }
				input.getOrNull(element.y + 1)?.getOrNull(element.x + 1)?.let { elements.add(it) }
				
				list.add(elements)
			}
		}
		
		return list
	}
	
}
