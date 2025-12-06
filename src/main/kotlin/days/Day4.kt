package fr.vcernuta.days

import fr.vcernuta.Environment

private enum class State { Empty, Paper }
private data class GridItem(val x: Int, val y: Int, var state: State)

class Day4(environment: Environment) : Day(4, environment) {
	
	override fun part1(): Number {
		val input = readInput().split("\n").map { it.split("") }
		val grid = createGrid(input)
		
		var result = 0
		for (line in parse(grid)) {
			if (line.value.count { it.state == State.Paper } < 4) {
				result += 1
			}
		}
		
		return result
	}
	
	override fun part2(): Number {
		val input = readInput().split("\n").map { it.split("") }
		val grid = createGrid(input)
		
		var papers = 0
		while (true) {
			val clone = grid.map { it.map { v -> v.copy() } }
			
			var result = 0
			for (line in parse(clone)) {
				if (line.value.count { it.state == State.Paper } < 4) {
					grid[line.key.y][line.key.x].state = State.Empty
					result += 1
				}
			}
			
			if (result == 0) {
				break
			}
			
			papers += result
		}
		
		return papers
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
	
	private fun parse(input: List<List<GridItem>>): Map<GridItem, List<GridItem>> {
		val list = mutableMapOf<GridItem, List<GridItem>>()
		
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
				
				list[element] = elements
			}
		}
		
		return list
	}
	
}
