package fr.vcernuta

import fr.vcernuta.days.Day1
import fr.vcernuta.days.Day2

enum class Environment {
	Test,
	Live,
}

fun Environment.toFilename(): String {
	return when (this) {
		Environment.Live -> "input.txt"
		Environment.Test -> "test.txt"
	}
}

fun main() {
	val environment = Environment.Live
	val day = 2
	
	val days = mapOf(
		1 to Day1(environment),
		2 to Day2(environment),
	)
	
	val currentDay = days[day]
	if (currentDay == null) {
		println("Day $day does not exists")
		return
	}
	
	println("Part 1 : ${currentDay.part1()}")
	println("Part 2 : ${currentDay.part2()}")
}
