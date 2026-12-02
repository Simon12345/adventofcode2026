package day2

import day2.WayPoint.Companion.distanceBetween
import day2.WayPoint.Companion.wayPointWithMaxDistance

private const val input =
    "ogovovbbvooobbvorgogbgvrovgogvgvrgvggvrgvbrbvvgroooooooovvgrvgvggoboobgggobrvgooogggoogobbvogggobvovoggvgogvrogrogobbboggvogooggogobogvggbvgovoobgvggoooobrrrorovggoorgogggooovooogvbvgrgrgrobovrgvggbbborgvgbvogovvogvvvvogvvrorbgvbvvgbrvrgobvbvvoogvbvvvvrovrggvbvobgovgogovovbbggrrggvvvggggggovgbrgoogbrrgoooorvgvgbgorrogobbobrgvbogovgogrgvgovrovogvovgoorobrovbbgoggvvgorvoorogggooogovrbroogobrovvgggrobrvvoogrvgoogvgoggoobogovvggvvbogbgboooogrogoovogrovgoggogvbovogvooobvggggrobgovrgggovogogggobggbovrobrgovobggvgrvovobgvvbgvrvbvoovogvogobvgrgovogvooggbovobvggvorrgvrgovogrvbgogvvbbrbovrrovgvgbovggrbgrgborgbvovoobovgboogroogrvrgobogrbvoovggoogvoovvovgbovgogobgvvvrbgbgrvgoooovorvvbbrrroobogogvbvgbvooggrgvvggvrvrorbvgvooggrbbrogbovvbgoggovvgobobrbvgvoboggbgogovgoobvvgooooobovoobvgrbgroggorovvgoggogvororvggbrrbbvrvorogoorvrgorbrvrgrgboovvoroorrvrrgogooogvvgbvgogorrggbgogobgboooogrvovbvoooggvvrgobroogovvrgoggvrgoooogroovogrbvgoobggggobgvgovgvovbvgorgobgvrggbgboggooorvvoobobvggbgogorbvvrvovgggrg"
private val program = input
    .map { WayPoint.valueOf(it.toString()) }

private enum class WayPoint {
    r,
    o,
    y,
    g,
    b,
    v;

    companion object {
        fun distanceBetween(from: WayPoint, to: WayPoint): Int {
            if (isBefore(from, to)) {
                return entries.indexOf(to) - entries.indexOf(from)
            }
            return entries.size - entries.indexOf(from) + entries.indexOf(to)
        }

        fun wayPointWithMaxDistance(from: WayPoint, adjustedProgram: List<WayPoint>): WayPoint {
            val possibleWayPoints = adjustedProgram.toSet()
            return possibleWayPoints.maxBy { distanceBetween(from, it) }
        }

        private fun isBefore(from: WayPoint, to: WayPoint): Boolean {
            return entries.indexOf(from) < entries.indexOf(to)
        }
    }
}

fun part1(): Int {
    val initialWayPoint = WayPoint.r
    var currentPosition: WayPoint? = null
    var previousPosition: WayPoint? = null

    val sum = program.sumOf { nextWayPoint ->

        currentPosition = initializeCurrentPosition(currentPosition, initialWayPoint, previousPosition)

        distanceBetween(currentPosition!!, nextWayPoint)
            .also { previousPosition = nextWayPoint }
    }
    return sum
}

fun part2(): Int {
    val initialWayPoint = WayPoint.r
    var currentPosition: WayPoint? = null
    var previousPosition: WayPoint? = null
    val adjustedPlan = program.toMutableList()

    var sum = 0
    while (adjustedPlan.isNotEmpty()) {
        currentPosition = previousPosition ?: initialWayPoint
        val wayPointWithMaxDistance = wayPointWithMaxDistance(currentPosition, adjustedPlan)
        val distance = distanceBetween(currentPosition, wayPointWithMaxDistance)
        sum += distance

        adjustedPlan.remove(wayPointWithMaxDistance)
        previousPosition = wayPointWithMaxDistance
    }

    return sum
}


fun main() {
    val part1Answer = part1()
    val part2Answer = part2()

    // println("Sum: $part1Answer")
    println("Sum: $part2Answer")

}

private fun initializeCurrentPosition(
    currentPosition: WayPoint?,
    initialWayPoint: WayPoint,
    previousPosition: WayPoint?
): WayPoint? = if (currentPosition == null) {
    initialWayPoint
} else {
    previousPosition
}

