package fr.vcernuta

import fr.vcernuta.days.*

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
    val day = 9

	val days = mapOf(
		1 to Day1(environment),
		2 to Day2(environment),
		3 to Day3(environment),
		4 to Day4(environment),
		5 to Day5(environment),
		6 to Day6(environment),
		7 to Day7(environment),
        8 to Day8(environment),
        9 to Day9(environment),
	)

	val currentDay = days[day]
	if (currentDay == null) {
		println("Day $day does not exists")
		return
	}

	println("Part 1 : ${currentDay.part1()}")
	println("Part 2 : ${currentDay.part2()}")
}
