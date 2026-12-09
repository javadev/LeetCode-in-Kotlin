package g4001_4100.s4064_longest_subarray_divisible_by_k_with_at_most_one_negation_ii

// #Hard #Array #Hash_Table #Binary_Search #Prefix_Sum #Senior_Staff #Biweekly_Contest_192
// #2026_12_08_Time_31_ms_(96.00%)_Space_126.27_MB_(36.00%)

import java.util.stream.IntStream
import kotlin.math.max

class Solution {
    fun longestSubarray(nums: IntArray, k: Int): Int {
        val n = nums.size
        val prefix = IntArray(n + 1)
        val doubled = IntArray(n)
        for (i in 0..<n) {
            prefix[i + 1] = Math.floorMod(prefix[i] + nums[i], k)
            doubled[i] = Math.floorMod(2 * nums[i], k)
        }
        val total = prefix[n]
        if (total == 0 || doubled.asList().stream().anyMatch { v: Int -> v == total }) {
            return n
        }
        val last = IntArray(2 * k)
        last.fill(-1)
        for (i in 0..n) {
            last[prefix[i] + k] = i
            last[prefix[i]] = last[prefix[i] + k]
        }
        val nxt = IntArray(k)
        val after = IntArray(n)
        nxt.fill(n)
        for (i in n - 1 downTo 0) {
            after[i] = nxt[doubled[i]]
            nxt[doubled[i]] = i
        }
        val values = IntStream.range(0, k).filter { v: Int -> nxt[v] < n }.toArray()
        var best = 0
        val seen = BooleanArray(k)
        var start = 0
        while (start < n && n - start > best) {
            val c = prefix[start]
            if (!seen[c]) {
                seen[c] = true
                best = max(best, last[c] - start)
                for (v in values) {
                    if (nxt[v] < last[c + v]) {
                        best = max(best, last[c + v] - start)
                    }
                }
            }
            nxt[doubled[start]] = after[start]
            start++
        }
        return best
    }
}
