package g4001_4100.s4063_longest_subarray_divisible_by_k_with_at_most_one_negation_i

// #Medium #Array #Hash_Table #Prefix_Sum #Staff #Biweekly_Contest_192
// #2026_12_08_Time_28_ms_(97.27%)_Space_46.32_MB_(86.34%)

import kotlin.math.max

class Solution {
    fun longestSubarray(nums: IntArray, k: Int): Int {
        val n = nums.size
        var best = 0
        val seenAt = IntArray(k)
        seenAt.fill(-1)
        var l = 0
        while (l < n && n - l > best) {
            var total: Long = 0
            for (r in l..<n) {
                total += nums[r].toLong()
                seenAt[Math.floorMod(2 * nums[r], k)] = l
                val s = Math.floorMod(total, k.toLong()).toInt()
                if (s == 0 || seenAt[s] == l) {
                    best = max(best, r - l + 1)
                }
            }
            l++
        }
        return best
    }
}
