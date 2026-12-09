package g4001_4100.s4051_count_subarrays_with_distant_sums

// #Hard #Array #Binary_Search #Prefix_Sum #Segment_Tree #Binary_Indexed_Tree #Senior_Staff
// #Biweekly_Contest_191 #2026_12_08_Time_40_ms_(100.00%)_Space_92.50_MB_(45.28%)

class Solution {
    fun distantSubarrays(nums: IntArray, goal: Long, k: Int): Long {
        val totalSubarrays = nums.size.toLong() * (nums.size + 1) / 2
        if (k == 0) {
            return totalSubarrays
        }
        val prefixSum = LongArray(nums.size + 1)
        for (i in nums.indices) {
            prefixSum[i + 1] = prefixSum[i] + nums[i]
        }
        val rangeFloor = goal - k + 1
        val rangeCeil = goal + k - 1
        return (
            totalSubarrays -
                this.mergeSort(
                    prefixSum,
                    0,
                    prefixSum.size,
                    rangeFloor,
                    rangeCeil,
                    LongArray(prefixSum.size),
                )
            )
    }

    private fun mergeSort(
        prefixSum: LongArray,
        from: Int,
        to: Int,
        rangeFloor: Long,
        rangeCeil: Long,
        buffer: LongArray,
    ): Long {
        if (from + 1 == to) {
            return 0
        }
        val mid = from + (to - from) / 2
        val count =
            (
                this.mergeSort(prefixSum, from, mid, rangeFloor, rangeCeil, buffer) +
                    this.mergeSort(prefixSum, mid, to, rangeFloor, rangeCeil, buffer) +
                    this.countSubarrays(prefixSum, from, mid, to, rangeFloor, rangeCeil)
                )
        if (prefixSum[mid - 1] <= prefixSum[mid]) {
            return count
        }
        var i = from
        var j = mid
        var k = from
        while (i < mid && j < to) {
            buffer[k++] = if (prefixSum[i] < prefixSum[j]) prefixSum[i++] else prefixSum[j++]
        }
        while (i < mid) {
            buffer[k++] = prefixSum[i++]
        }
        System.arraycopy(buffer, from, prefixSum, from, k - from)
        return count
    }

    private fun countSubarrays(
        prefixSum: LongArray,
        from: Int,
        mid: Int,
        to: Int,
        rangeFloor: Long,
        rangeCeil: Long,
    ): Long {
        var from = from
        var i = mid
        var j = mid
        var count: Long = 0
        while (from < mid) {
            val sumCeil = rangeCeil + prefixSum[from]
            val sumFloor = rangeFloor + prefixSum[from++]
            while (i < to && prefixSum[i] < sumFloor) {
                i++
            }
            while (j < to && prefixSum[j] <= sumCeil) {
                j++
            }
            count += (j - i).toLong()
        }
        return count
    }
}
