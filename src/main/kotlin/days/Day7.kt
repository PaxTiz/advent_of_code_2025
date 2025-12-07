package fr.vcernuta.days

import fr.vcernuta.Environment

private typealias Point = Pair<Int, Int>

class Day7(environment: Environment) : Day(7, environment) {
	
	override fun part1(): Number {
		val input = readInput().split("\n").map { it.split("") }
		
		val startingPoint = startingPoint(input)
		var currentPositions = mutableSetOf(startingPoint)
		var total = 0
		
		for (index in 0..<input.size - 1) {
			val newPositions = mutableSetOf<Point>()
			for (position in currentPositions) {
				val currentElement = input[position.first + 1][position.second]
				if (currentElement == ".") {
					newPositions.add(Point(position.first + 1, position.second))
				} else if (currentElement == "^") {
					newPositions.add(Point(position.first + 1, position.second - 1))
					newPositions.add(Point(position.first + 1, position.second + 1))
					total += 1
				}
			}
			
			currentPositions = newPositions
		}
		
		return total
	}
	
	override fun part2(): Number {
		return 0
	}
	
	private fun startingPoint(input: List<List<String>>): Point {
		var point = Point(0, 0)
		
		for (y in 0..<input.size) {
			for (x in 0..<input[y].size) {
				if (input[y][x] == "S") {
					point = Point(y, x)
					break
				}
			}
		}
		
		return point
	}
	
}
