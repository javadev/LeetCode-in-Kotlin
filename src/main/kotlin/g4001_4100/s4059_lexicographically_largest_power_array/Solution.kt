package g4001_4100.s4059_lexicographically_largest_power_array

// #Hard #Array #Greedy #Bit_Manipulation #Principal #Weekly_Contest_520
// #2026_12_08_Time_5_ms_(100.00%)_Space_82.02_MB_(69.57%)

import kotlin.math.max

class Solution {
    fun largestPower(nums: IntArray): IntArray {
        var m = 0
        for (num in nums) {
            m = max(m, num and 32767)
        }
        val counts = IntArray(m + 1)
        val output = IntArray(15)
        for (num in nums) {
            counts[num and 32767]++
        }
        var i = m
        var j = m
        while (i > 0) {
            if (counts[i] != 0) {
                if ((i and j) < i) {
                    counts[i and j] += counts[i]
                } else {
                    for (k in 14 downTo 0) {
                        if ((i and (1 shl k)) > 0) {
                            output[14 - k] += counts[i]
                        }
                    }
                    j = i
                }
            }
            i--
        }
        return output
    }
}
