package g4001_4100.s4049_count_values_with_equally_spaced_occurrences_ii

// #Medium #Array #Hash_Table #Senior #Biweekly_Contest_191
// #2026_12_08_Time_53_ms_(98.56%)_Space_207.86_MB_(91.39%)

class Solution {
    fun countSpecialIntegers(nums: IntArray): Int {
        val occurrences: MutableMap<Int?, Trail> = HashMap<Int?, Trail>()
        for (i in nums.indices) {
            val trail = occurrences[nums[i]]
            if (trail == null) {
                occurrences[nums[i]] = Trail(i)
            } else {
                val nextGap = i - trail.last
                if (trail.count == 1) {
                    trail.gap = nextGap
                } else if (trail.gap != nextGap) {
                    trail.broken = true
                }
                trail.last = i
                trail.count++
            }
        }
        var result = 0
        for (trail in occurrences.values) {
            if (trail.count >= 3 && !trail.broken) {
                result++
            }
        }
        return result
    }

    private class Trail(var last: Int) {
        var count: Int = 1
        var gap: Int = 0
        var broken: Boolean = false
    }
}
