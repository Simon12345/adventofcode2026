package day2

import day2.WayPoint.Companion.distanceBetween

private const val input =
    "ogovovbbvooobbvorgogbgvrovgogvgvrgvggvrgvbrbvvgroooooooovvgrvgvggoboobgggobrvgooogggoogobbvogggobvovoggvgogvrogrogobbboggvogooggogobogvggbvgovoobgvggoooobrrrorovggoorgogggooovooogvbvgrgrgrobovrgvggbbborgvgbvogovvogvvvvogvvrorbgvbvvgbrvrgobvbvvoogvbvvvvrovrggvbvobgovgogovovbbggrrggvvvggggggovgbrgoogbrrgoooorvgvgbgorrogobbobrgvbogovgogrgvgovrovogvovgoorobrovbbgoggvvgorvoorogggooogovrbroogobrovvgggrobrvvoogrvgoogvgoggoobogovvggvvbogbgboooogrogoovogrovgoggogvbovogvooobvggggrobgovrgggovogogggobggbovrobrgovobggvgrvovobgvvbgvrvbvoovogvogobvgrgovogvooggbovobvggvorrgvrgovogrvbgogvvbbrbovrrovgvgbovggrbgrgborgbvovoobovgboogroogrvrgobogrbvoovggoogvoovvovgbovgogobgvvvrbgbgrvgoooovorvvbbrrroobogogvbvgbvooggrgvvggvrvrorbvgvooggrbbrogbovvbgoggovvgobobrbvgvoboggbgogovgoobvvgooooobovoobvgrbgroggorovvgoggogvororvggbrrbbvrvorogoorvrgorbrvrgrgboovvoroorrvrrgogooogvvgbvgogorrggbgogobgboooogrvovbvoooggvvrgobroogovvrgoggvrgoooogroovogrbvgoobggggobgvgovgvovbvgorgobgvrggbgboggooorvvoobobvggbgogorbvvrvovgggrg"
private val program = input.map { WayPoint.valueOf(it.toString()) }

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


        private fun isBefore(from: WayPoint, to: WayPoint): Boolean {
            return entries.indexOf(from) < entries.indexOf(to)
        }
    }
}

private fun main() {
    val initialWayPoint = WayPoint.r
    var currentPosition: WayPoint? = null
    var previousPosition: WayPoint? = null

    val sum = program.sumOf { nextWayPoint ->

        currentPosition = initializeCurrentPosition(currentPosition, initialWayPoint, previousPosition)

        println("currentPosition: $currentPosition")
        println("previousPosition: $currentPosition")
        println("nextWaypoint: $nextWayPoint")

        val distance = distanceBetween(currentPosition!!, nextWayPoint)
            .also { previousPosition = nextWayPoint}

        println("distance from $currentPosition to $nextWayPoint: $distance")
        distance
    }

    println("Sum: $sum")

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