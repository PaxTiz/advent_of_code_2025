package fr.vcernuta.days

import fr.vcernuta.Environment
import kotlin.math.absoluteValue

class Day9(environment: Environment) : Day(9, environment) {

    override fun part1(): Number {
        val input = readInput().split("\n").map {
            val (left, right) = it.split(",")
            Pair(left.toLong(), right.toLong())
        }

        return findLargestArea(input)
    }

    override fun part2(): Number {
        return 0
    }

    private fun area(left: Pair<Long, Long>, right: Pair<Long, Long>): Long {
        val x = (left.first - right.first).absoluteValue
        val y = (left.second - right.second).absoluteValue
        return (x + 1) * (y + 1)
    }

    private fun findLargestArea(input: List<Pair<Long, Long>>): Long {
        var area = 0L

        for (left in input) {
            for (right in input) {
                val current = area(left, right)
                if (current > area) {
                    area = current
                }
            }
        }

        return area
    }

}
