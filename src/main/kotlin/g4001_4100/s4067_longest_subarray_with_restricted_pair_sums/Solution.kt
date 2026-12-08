package g4001_4100.s4067_longest_subarray_with_restricted_pair_sums

// #Medium #Array #Hash_Table #Sliding_Window #Staff #Weekly_Contest_521
// #2026_12_08_Time_19_ms_(89.57%)_Space_45.76_MB_(92.64%)

import kotlin.math.max

class Solution {
    fun maxSubarray(nums: IntArray): Int {
        val n = nums.size
        val count = IntArray(505)
        val mask = LongArray(8)
        var ans = 0
        var l = 0
        for (r in 0..<n) {
            val x = nums[r]
            while (hasConflict(x, count, mask)) {
                val remove = nums[l++]
                count[remove]--
                if (count[remove] == 0) {
                    mask[remove shr 6] = mask[remove shr 6] and (1L shl (remove and 63)).inv()
                }
            }
            count[x]++
            if (count[x] == 1) {
                mask[x shr 6] = mask[x shr 6] or (1L shl (x and 63))
            }
            ans = max(ans, r - l + 1)
        }
        return ans
    }

    private fun hasConflict(x: Int, count: IntArray, mask: LongArray): Boolean {
        val wordShift = x shr 6
        val bitShift = x and 63
        for (i in 0..7) {
            val src1 = i + wordShift
            if (src1 >= 8) {
                break
            }
            var shifted = mask[src1] ushr bitShift
            if (bitShift > 0 && src1 + 1 < 8) {
                shifted = shifted or (mask[src1 + 1] shl (64 - bitShift))
            }
            if ((mask[i] and shifted) != 0L) {
                return true
            }
        }
        for (i in 1..x / 2) {
            val comp = x - i
            if (i == comp) {
                if (count[i] >= 2) {
                    return true
                }
            } else {
                val hasI = (mask[i shr 6] and (1L shl (i and 63))) != 0L
                val hasComp = (mask[comp shr 6] and (1L shl (comp and 63))) != 0L
                if (hasI && hasComp) {
                    return true
                }
            }
        }
        return false
    }
}
