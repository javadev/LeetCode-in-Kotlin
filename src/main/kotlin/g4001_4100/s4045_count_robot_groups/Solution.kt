package g4001_4100.s4045_count_robot_groups

// #Medium #Array #Stack #Monotonic_Stack #Staff #Weekly_Contest_518
// #2026_11_30_Time_2_ms_(100.00%)_Space_99.48_MB_(65.57%)

class Solution {
    fun countGroups(position: IntArray, speed: IntArray, distance: Int): Int {
        var groups = 0
        var leftPos = position[position.size - 1]
        var curSpeed = speed[speed.size - 1]
        for (i in position.indices.reversed()) {
            if (leftPos - position[i] <= distance || curSpeed < speed[i]) {
                leftPos = position[i]
            } else {
                groups++
                leftPos = position[i]
                curSpeed = speed[i]
            }
        }
        return groups + 1
    }
}
