package g4001_4100.s4058_maximum_pulse_value_after_one_subarray_rotation

// #Medium #Array #Dynamic_Programming #Prefix_Sum #Staff #Weekly_Contest_520
// #2026_12_08_Time_5_ms_(82.35%)_Space_120.54_MB_(49.02%)

import kotlin.math.max

class Solution {
    fun maxValue(nums: IntArray): Long {
        val n = nums.size
        var pulse: Long = 0
        for (i in 0..<n) {
            pulse += (if ((i and 1) > 0) -nums[i] else nums[i]).toLong()
        }
        var kadane: Long = 0
        for (p in 0..1) {
            var cur: Long = 0
            var i = p
            while (i < n - 1) {
                var d = nums[i + 1].toLong() - nums[i]
                if (p > 0) {
                    d = -d
                }
                cur = max(d, cur + d)
                kadane = max(kadane, 2 * cur)
                i += 2
            }
        }
        return max(pulse, pulse + kadane)
    }
}
