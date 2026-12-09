package g4001_4100.s4050_minimum_days_to_score_exactly_n_points

// #Medium #Dynamic_Programming #Math #Staff #Biweekly_Contest_191
// #2026_12_08_Time_39_ms_(98.92%)_Space_45.36_MB_(75.81%)

import kotlin.math.min

class Solution {
    fun minDays(n: Int): Int {
        val dp = IntArray(n + 1)
        dp.fill(1000000000)
        dp[0] = 0
        var v = 1
        var k = 1
        while (v <= n) {
            dp[v] = k
            for (i in v + 1..min(n, v + v)) {
                dp[i] = min(dp[i], dp[i - v] + k + 1)
            }
            k++
            v += k
        }
        return dp[n]
    }
}
