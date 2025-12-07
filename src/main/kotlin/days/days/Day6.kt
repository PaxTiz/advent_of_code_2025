package fr.vcernuta.days.days

import fr.vcernuta.Environment
import fr.vcernuta.days.Day

data class Problem(var operation: String, val numbers: MutableList<Long>)

class Day6(environment: Environment) : Day(6, environment) {
	
	override fun part1(): Number {
		val input = readInput()
		val problemsCount = input.split("\n")
			.first()
			.split(" ")
			.map { it.trim() }
			.filter { it.isNotEmpty() }
			.size
		
		val problems = mutableListOf<Problem>()
		for (i in 0..<problemsCount) {
			problems.add(Problem("", mutableListOf()))
		}
		
		val lines = input.split("\n")
		for (line in lines.take(lines.size - 1)) {
			val numbers = line.split(" ")
				.map { it.trim() }
				.filter { it.isNotEmpty() }
			
			for (index in 0..<numbers.size) {
				problems[index].numbers.add(numbers[index].toLong())
			}
		}
		
		val operations = lines.last()
			.split("")
			.map { it.trim() }
			.filter { it.isNotEmpty() }
		for (index in 0..<operations.size) {
			problems[index].operation = operations[index]
		}
		
		var total = 0L
		for (problem in problems) {
			val computed = problem.numbers.fold(0L) { current, n ->
				if (problem.operation == "+") {
					current + n
				} else {
					val base = if (current == 0L) 1 else current
					base * n
				}
			}
			
			total += computed
		}
		
		return total
	}
	
	override fun part2(): Number {
		return 0
	}
	
}
