package fr.vcernuta.days

import fr.vcernuta.Environment
import fr.vcernuta.Point3D
import kotlin.math.pow
import kotlin.math.sqrt

fun <T> List<T>.permute(): List<Pair<T, T>> {
    val result = mutableListOf<Pair<T, T>>()

    for (left in this) {
        for (right in this) {
            if (left == right) {
                continue
            }

            val exists = result.find {
                (it.first == left && it.second == right) || (it.first == right && it.second == left)
            }

            if (exists == null) {
                result.add(Pair(left, right))
            }
        }
    }

    return result
}

class Day8(environment: Environment) : Day(8, environment) {

    override fun part1(): Number {
        val input = readInput().split("\n").map {
            val (x, y, z) = it.split(",").map { v -> v.toDouble() }
            Point3D(x, y, z)
        }

        val combinations = input.permute()

        val distances = mutableListOf<Pair<Double, Pair<Point3D, Point3D>>>()
        for (combination in combinations) {
            val distance = distance(combination.first, combination.second)
            distances.add(Pair(distance, Pair(combination.first, combination.second)))
        }

        val circuits = mutableListOf<MutableSet<Point3D>>()
        for (distance in distances.sortedBy { it.first }.take(10)) {
            val (distance, point) = distance

            var found = false
            for (index in 0..<circuits.size) {
                if (circuits[index].contains(point.first)) {
                    circuits[index].add(point.second)
                    found = true
                    break
                }
                if (circuits[index].contains(point.second)) {
                    circuits[index].add(point.first)
                    found = true
                    break
                }
            }

            if (!found) {
                val list = mutableSetOf(point.first, point.second)
                circuits.add(list)
            }
        }

        println(circuits)

        return 0
    }

    override fun part2(): Number {
        return 0
    }

    private fun distance(left: Point3D, right: Point3D): Double {
        val x = (right.first - left.first).pow(2)
        val y = (right.second - left.second).pow(2)
        val z = (right.third - left.third).pow(2)

        return sqrt(x + y + z)
    }

}
