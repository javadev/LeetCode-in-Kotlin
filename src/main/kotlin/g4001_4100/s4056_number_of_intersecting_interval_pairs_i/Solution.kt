package g4001_4100.s4056_number_of_intersecting_interval_pairs_i

// #Easy #Array #Sorting #Binary_Search #Enumeration #Mid_Level #Weekly_Contest_520
// #2026_12_08_Time_2_ms_(99.81%)_Space_46.58_MB_(45.30%)

class Solution {
    fun countIntersectingIntervals(intervals: Array<IntArray>): Int {
        val n = intervals.size
        val freq = IntArray(101)
        for (interval in intervals) {
            ++freq[interval[1]]
        }
        val prefix = IntArray(101)
        for (i in 0..99) {
            prefix[i + 1] = prefix[i] + freq[i]
        }
        var disjoint: Long = 0
        for (interval in intervals) {
            disjoint += prefix[interval[0]].toLong()
        }
        val total = n.toLong() * (n - 1) ushr 1
        return (total - disjoint).toInt()
    }
}
