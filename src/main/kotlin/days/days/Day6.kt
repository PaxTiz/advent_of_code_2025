package fr.vcernuta.days.days

import fr.vcernuta.Environment
import fr.vcernuta.days.Day

data class Problem(var operation: String, var numbers: MutableList<Long>)

fun <T> List<List<T>>.transpose(): List<List<T>> {
	return (this[0].indices).map { i -> (this.indices).map { j -> this[j][i] } }
}

class Day6(environment: Environment) : Day(6, environment) {
	
	override fun part1(): Number {
		val problems = createProblems(reversed = false)
		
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
		val problems = createProblems(reversed = true)
		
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
	
	private fun createProblems(reversed: Boolean): MutableList<Problem> {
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
		if (reversed) {
			val transposed = lines.take(lines.size - 1)
				.map { it.split("") }
				.transpose()
			
			var index = 0
			var numbers = mutableListOf<Long>()
			for (line in transposed) {
				val number = line.joinToString("").trim()
				if (number.isEmpty()) {
					if (numbers.isNotEmpty()) {
						problems[index].numbers = numbers
						numbers = mutableListOf()
						index += 1
					}
				} else {
					numbers.add(number.toLong())
				}
			}
		} else {
			for (line in lines.take(lines.size - 1)) {
				val numbers = line.split(" ")
					.map { it.trim() }
					.filter { it.isNotEmpty() }
				
				for (index in 0..<numbers.size) {
					problems[index].numbers.add(numbers[index].toLong())
				}
			}
		}
		
		val operations = lines.last()
			.split("")
			.map { it.trim() }
			.filter { it.isNotEmpty() }
		for (index in 0..<operations.size) {
			problems[index].operation = operations[index]
		}
		
		return problems
	}
	
}
