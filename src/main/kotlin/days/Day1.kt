package fr.vcernuta.days

import fr.vcernuta.Environment
import kotlin.math.absoluteValue

private enum class Direction { Left, Right }
private data class Element(val direction: Direction, val amount: Int)

private fun Char.toDirection() = if (this == 'L') Direction.Left else Direction.Right


class Day1(environment: Environment) : Day(1, environment) {
	
	override fun part1(): Number {
		val lines = readInput().split("\n").map {
			Element(
				direction = it.first().toDirection(),
				amount = it.slice(1..<it.length).toInt()
			)
		}
		
		var current = 50
		var zeroes = 0
		
		for (line in lines) {
			println("current = $current // line = $line")
			
			val newValue = if (line.direction == Direction.Left) {
				applyLeft(current, line.amount)
			} else {
				applyRight(current, line.amount)
			}
			
			current = newValue
			if (current == 0 || current == 100) {
				zeroes += 1
			}
		}
		
		return zeroes
	}
	
	override fun part2(): Number {
		return 0
	}
	
	private fun applyLeft(current: Int, amount: Int): Int {
		val result = current - amount
		if (result.absoluteValue > 100) {
			return applyLeft(result.absoluteValue, result)
		}
		
		return result
	}
	
	private fun applyRight(current: Int, amount: Int): Int {
		val result = 100 - amount
		if (result > 100) {
			return 100 - applyRight(current, result)
		}
		
		return result
	}
	
}
