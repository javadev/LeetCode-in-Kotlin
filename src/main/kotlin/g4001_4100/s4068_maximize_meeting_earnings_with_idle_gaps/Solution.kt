package g4001_4100.s4068_maximize_meeting_earnings_with_idle_gaps

// #Hard #Array #Dynamic_Programming #Sorting #Binary_Search #Senior_Staff #Weekly_Contest_521
// #2026_12_08_Time_34_ms_(89.26%)_Space_213.62_MB_(44.63%)

import java.util.function.ToIntFunction
import kotlin.math.max

class Solution {
    fun maxEarnings(meetings: Array<IntArray>): Long {
        meetings.sortWith(Comparator.comparingInt<IntArray>(ToIntFunction { a: IntArray -> a[1] }))
        val ends = LongArray(meetings.size + 1)
        val best = LongArray(meetings.size + 1)
        ends[0] = -1
        best[0] = Long.MIN_VALUE / 2
        var size = 1
        var ans: Long = 0
        for (m in meetings) {
            val s = m[0].toLong()
            val e = m[1].toLong()
            var r = m[2].toLong()
            var lo = 0
            var hi = size
            while (lo < hi) {
                val mid = (lo + hi) ushr 1
                if (ends[mid] <= s) {
                    lo = mid + 1
                } else {
                    hi = mid
                }
            }
            val prev = s + best[lo - 1]
            if (prev > 0) {
                r += prev
            }
            ans = max(ans, r)
            if (r - e > best[size - 1]) {
                ends[size] = e
                best[size++] = r - e
            }
        }
        return ans
    }
}
