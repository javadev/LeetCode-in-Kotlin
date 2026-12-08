package g4001_4100.s4057_number_of_intersecting_interval_pairs_ii

// #Medium #Array #Sorting #Binary_Search #Staff #Weekly_Contest_520
// #2026_12_08_Time_31_ms_(85.59%)_Space_223.79_MB_(51.97%)

class Solution {
    fun countIntersectingIntervals(`in`: Array<IntArray?>): Long {
        val n = `in`.size
        val st = IntArray(n)
        val en = IntArray(n)
        for (i in 0..<n) {
            st[i] = `in`[i]!![0]
            en[i] = `in`[i]!![1]
        }
        st.sort()
        en.sort()
        var ans: Long = 0
        var idx = 0
        for (i in 0..<n) {
            while (en[idx] < st[i]) {
                idx++
            }
            ans += (i - idx).toLong()
        }
        return ans
    }
}
