package g4001_4100.s4053_minimum_operations_to_make_every_element_palindromic

// #Medium #Array #Binary_Search #Staff #Weekly_Contest_519
// #2026_12_08_Time_52_ms_(98.99%)_Space_110.17_MB_(90.91%)

import kotlin.math.pow

class Solution {
    fun minOperations(nums: IntArray): Long {
        var res: Long = 0
        for (x in nums) {
            val arr: IntArray
            val cnt: Int
            if ((x and 1) == 0) {
                arr = ev
                cnt = ec
            } else {
                arr = od
                cnt = oc
            }
            var lo = 0
            var hi = cnt
            while (lo < hi) {
                val mid = (lo + hi) ushr 1
                if (arr[mid] >= x) {
                    hi = mid
                } else {
                    lo = mid + 1
                }
            }
            var best = Int.MAX_VALUE
            if (lo < cnt) {
                best = arr[lo] - x
            }
            if (lo > 0) {
                val d = x - arr[lo - 1]
                if (d < best) {
                    best = d
                }
            }
            res += (best shr 1).toLong()
        }
        return res
    }

    companion object {
        var ev: IntArray = IntArray(110005)
        var od: IntArray = IntArray(110005)
        var ec: Int = 0
        var oc: Int = 0

        init {
            for (len in 1..9) {
                val hl = (len + 1) / 2
                val start = if (hl == 1) 1 else 10.0.pow(hl.toDouble() - 1).toInt()
                val end = if (hl == 1) 9 else 10.0.pow(hl.toDouble()).toInt() - 1
                for (h in start..end) {
                    var x = h
                    var t = if ((len and 1) == 1) h / 10 else h
                    while (t > 0) {
                        x = x * 10 + t % 10
                        t /= 10
                    }
                    if ((x and 1) == 0) {
                        ev[ec++] = x
                    } else {
                        od[oc++] = x
                    }
                }
            }
            od[oc++] = 1000000001
            ev[ec++] = 2000000002
        }
    }
}
