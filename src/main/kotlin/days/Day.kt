package fr.vcernuta.days

import fr.vcernuta.Environment
import fr.vcernuta.toFilename
import java.io.File

abstract class Day(val day: Int, val environment: Environment) {
	
	abstract fun part1(): Number
	abstract fun part2(): Number
	
	fun readInput(): String {
		val file = File("./inputs/$day/${environment.toFilename()}")
		return file.readText().trim()
	}
	
	fun debug(callback: () -> Unit) {
		if (environment == Environment.Test) {
			callback()
		}
	}
}
