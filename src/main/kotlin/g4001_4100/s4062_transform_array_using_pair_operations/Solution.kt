package g4001_4100.s4062_transform_array_using_pair_operations

// #Medium #Array #Brainteaser #Senior #Biweekly_Contest_192
// #2026_12_08_Time_2_ms_(76.92%)_Space_174.69_MB_(84.62%)

class Solution {
    fun canTransform(source: IntArray, target: IntArray): Boolean = sum(source) == sum(target)

    private fun sum(arr: IntArray): Long {
        var sum: Long = 0
        for (x in arr) {
            sum += x.toLong()
        }
        return sum
    }
}
