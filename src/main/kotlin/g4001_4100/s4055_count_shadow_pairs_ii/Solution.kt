package g4001_4100.s4055_count_shadow_pairs_ii

// #Hard #Array #Sorting #Binary_Search #Stack #Monotonic_Stack #Divide_and_Conquer #Segment_Tree
// #Binary_Indexed_Tree #Senior_Staff #Weekly_Contest_519
// #2026_12_08_Time_75_ms_(98.00%)_Space_56.87_MB_(90.00%)

class Solution {
    private lateinit var vals: IntArray
    private lateinit var temp: IntArray
    private lateinit var sidx: IntArray
    private lateinit var lidx: IntArray

    private fun solve(left: Int, right: Int, lval: Int, hval: Int): Int {
        if (right - left <= 1 || hval - lval <= 1) {
            return 0
        }
        val midValue = lval + (hval - lval) / 2
        var smallTop = 0
        var largeTop = 0
        var smallCount = 0
        var ans = 0
        for (i in left until right) {
            if (vals[i] < midValue) {
                while (smallTop > 0 && vals[sidx[smallTop - 1]] < vals[i]) {
                    smallTop--
                }
                sidx[smallTop++] = i
                smallCount++
            } else {
                while (largeTop > 0 && vals[lidx[largeTop - 1]] >= vals[i]) {
                    largeTop--
                }
                val blockerIdx = if (largeTop > 0) lidx[largeTop - 1] else left - 1
                var low = 0
                var high = smallTop
                while (low < high) {
                    val mid = low + (high - low) / 2
                    if (sidx[mid] <= blockerIdx) {
                        low = mid + 1
                    } else {
                        high = mid
                    }
                }
                ans += smallTop - low
                lidx[largeTop++] = i
            }
        }
        var p = left
        var q = left + smallCount
        for (i in left until right) {
            if (vals[i] < midValue) {
                temp[p++] = vals[i]
            } else {
                temp[q++] = vals[i]
            }
        }
        temp.copyInto(vals, destinationOffset = left, startIndex = left, endIndex = right)
        ans += solve(left, left + smallCount, lval, midValue)
        ans += solve(left + smallCount, right, midValue, hval)
        return ans
    }

    fun shadowPairs(nums: IntArray): Int {
        val n = nums.size
        val sortedNums = nums.clone()
        sortedNums.sort()
        var uniqueCount = 0
        for (i in 0 until n) {
            if (i == 0 || sortedNums[i] != sortedNums[i - 1]) {
                sortedNums[uniqueCount++] = sortedNums[i]
            }
        }
        vals = IntArray(n)
        temp = IntArray(n)
        sidx = IntArray(n)
        lidx = IntArray(n)
        for (i in 0 until n) {
            vals[i] = sortedNums.binarySearch(nums[i], fromIndex = 0, toIndex = uniqueCount)
        }
        return solve(0, n, 0, uniqueCount)
    }
}
