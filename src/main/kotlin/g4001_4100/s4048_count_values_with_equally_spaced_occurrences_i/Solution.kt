package g4001_4100.s4048_count_values_with_equally_spaced_occurrences_i

// #Easy #Array #Hash_Table #Mid_Level #Biweekly_Contest_191
// #2026_12_08_Time_2_ms_(97.32%)_Space_45.84_MB_(81.77%)

class Solution {
    fun countSpecialIntegers(nums: IntArray): Int {
        val n = nums.size
        var r = 0
        val freq = IntArray(100)
        for (c in nums) {
            freq[c - 1]++
        }
        for (i in 0..<n) {
            val c = nums[i]
            if (freq[c - 1] != 3) {
                continue
            }
            freq[c - 1] = -1
            var distance = 1
            while (i + (distance * 2) < n) {
                if (nums[i + distance] == c && nums[i + (distance * 2)] == c) {
                    r++
                    break
                }
                distance++
            }
        }
        return r
    }
}
