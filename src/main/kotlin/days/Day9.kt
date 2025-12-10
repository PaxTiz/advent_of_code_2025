package fr.vcernuta.days

import fr.vcernuta.Environment
import fr.vcernuta.Point
import kotlin.math.absoluteValue
import kotlin.math.max
import kotlin.math.min

/**
 * Nouvelle idée :
 *  - au lieu de créer le polygone au complet, on ne récupère que les points sur les côtés
 *  - pour chaque rectangle, on calcule la liste de tous les points et on regarde s'il intersecte
 */

class Day9(environment: Environment) : Day(9, environment) {

    override fun part1(): Number {
        val input = readInput().split("\n").map {
            val (left, right) = it.split(",")
            Point(x = left.toLong(), y = right.toLong())
        }

        return findLargestArea(input)
    }

    override fun part2(): Number {
        val input = readInput().split("\n").map {
            val (left, right) = it.split(",")
            Point(x = left.toLong(), y = right.toLong())
        }

        val inputsVals = input.toMutableList()
        inputsVals.add(input.first())

        val polygon = createPolygon(inputsVals)

        return findLargestAreaInPolygon(input, polygon)
    }

    private fun area(left: Point, right: Point): Long {
        val x = (left.x - right.x).absoluteValue
        val y = (left.y - right.y).absoluteValue
        return (x + 1) * (y + 1)
    }

    private fun findLargestArea(input: List<Point>): Long {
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

    private fun findLargestAreaInPolygon(input: List<Point>, polygon: Set<Point>): Long {
        var area = 0L

        for (left in input) {
            for (right in input) {
                // Si le rectangle n'est pas entièrement contenu dans le polygone, on skip
                if (!intersect(polygon, left, right)) {
                    continue
                }

                val current = area(left, right)
                if (current > area) {
                    area = current
                }
            }
        }

        return area
    }

    /**
     * Regarde si un rectangle est contenu dans un polygone
     */
    private fun intersect(polygon: Set<Point>, left: Point, right: Point): Boolean {
        val minX = min(left.x, right.x)
        val maxX = max(left.x, right.x)
        val minY = min(left.y, right.y)
        val maxY = max(left.y, right.y)

        for (y in minY..maxY) {
            for (x in minX..maxX) {
                if (!polygon.contains(Point(x, y))) {
                    return false
                }
            }
        }

        return true
    }

    /**
     * Crée la liste de tous les points d'un polygone à partir des sommets
     */
    private fun createPolygon(input: List<Point>): Set<Point> {
        var minX = Long.MAX_VALUE
        var maxX = Long.MIN_VALUE
        var minY = Long.MAX_VALUE
        var maxY = Long.MIN_VALUE

        for (point in input) {
            minX = min(minX, point.x)
            maxX = max(maxX, point.x)
            minY = min(minY, point.y)
            maxY = max(maxY, point.y)
        }

        val points = mutableSetOf<Point>()
        for (x in minX..maxX) {
            for (y in minY..maxY) {
                val point = Point(x, y)

                if (isInsidePolygon(input, point)) {
                    points.add(point)
                }
            }
        }

        return points
    }

    /**
     * Regarde si un point se trouve à l'intérieur d'un polygone
     */
    private fun isInsidePolygon(polygon: List<Point>, point: Point): Boolean {
        var inside = false
        val n = polygon.size

        for (i in 0 until n) {
            var p1 = polygon[i]
            var p2 = polygon[(i + 1) % n]

            if (point.x == p1.x && point.y == p1.y) {
                return true
            }

            if (p1.y == p2.y) {
                if (point.y == p1.y && point.x in min(p1.x, p2.x)..max(p1.x, p2.x)) {
                    return true
                }
            } else if (p1.x == p2.x) {
                if (point.x == p1.x && point.y in min(p1.y, p2.y)..max(p1.y, p2.y)) {
                    return true
                }
            }

            if (p1.y > p2.y) {
                val temp = p1
                p1 = p2
                p2 = temp
            }

            if (p1.y < point.y && point.y <= p2.y) {
                val xIntersect = if (p1.x == p2.x) {
                    p1.x
                } else {
                    (point.y - p1.y) * (p2.x - p1.x) / (p2.y - p1.y) + p1.x
                }

                if (point.x <= xIntersect) {
                    inside = !inside
                }
            }
        }

        return inside
    }

}
