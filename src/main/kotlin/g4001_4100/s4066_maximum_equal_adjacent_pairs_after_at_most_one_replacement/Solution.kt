package g4001_4100.s4066_maximum_equal_adjacent_pairs_after_at_most_one_replacement

// #Medium #Array #Hash_Table #Counting #Staff #Weekly_Contest_521
// #2026_12_08_Time_109_ms_(98.45%)_Space_135.12_MB_(99.07%)

import kotlin.math.max
import kotlin.math.min

class Solution {
    fun maxEqualAdjacentPairs(nums: IntArray): Int {
        val n = nums.size
        var basePairs = 0
        var maxGain = 0
        val pairCount: MutableMap<Long, Int> = HashMap<Long, Int>()
        for (i in 0..<n - 1) {
            val u = nums[i]
            val v = nums[i + 1]
            if (u == v) {
                basePairs++
            } else {
                val key = min(u, v) * 1000000001L + max(u, v)
                val count = pairCount.getOrDefault(key, 0) + 1
                pairCount[key] = count
                maxGain = max(maxGain, count)
            }
        }
        return basePairs + maxGain
    }
}
