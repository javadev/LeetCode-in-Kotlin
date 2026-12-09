package g4001_4100.s4065_rearrange_array_by_removing_distinct_values

// #Easy #Array #Hash_Table #Sorting #Heap_Priority_Queue #Simulation #Counting #Ordered_Set
// #Mid_Level #Weekly_Contest_521 #2026_12_08_Time_2_ms_(94.57%)_Space_46.37_MB_(75.21%)

class Solution {
    fun rearrangeArray(nums: IntArray): IntArray {
        val freq = IntArray(101)
        // Count frequency of each value
        for (num in nums) {
            freq[num]++
        }
        val ans = IntArray(nums.size)
        var index = 0
        // Repeat until all occurrences are removed
        while (index < nums.size) {
            // In each round, take one occurrence
            // of every value in ascending order
            for (num in 1..100) {
                if (freq[num] > 0) {
                    ans[index++] = num
                    freq[num]--
                }
            }
        }
        return ans
    }
}
