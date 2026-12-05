package g4001_4100.s4046_minimum_cost_path_with_at_most_k_turns

// #Hard #Array #Matrix #Heap_Priority_Queue #Shortest_Path #Graph_Theory #Senior_Staff
// #Weekly_Contest_518 #2026_11_30_Time_13_ms_(100.00%)_Space_46.43_MB_(97.54%)

import kotlin.math.min

class Solution {
    fun minCost(grid: Array<IntArray>, k: Int): Int {
        val m = grid.size
        val n = grid[0].size
        if (m == 1 && n == 1) {
            return grid[0][0]
        }
        var entry: Array<LongArray> = Array<LongArray>(m) { LongArray(n) }
        for (row in entry) {
            row.fill(INF)
        }
        entry[0][0] = grid[0][0].toLong()
        for (t in 0..k) {
            val next: Array<LongArray> = Array<LongArray>(m) { LongArray(n) }
            for (row in next) {
                row.fill(INF)
            }
            for (i in 0..<m) {
                var run: Long = INF
                for (j in 1..<n) {
                    run = min(run, entry[i][j - 1]) + grid[i][j]
                    next[i][j] = min(next[i][j], run)
                }
            }
            for (i in 0..<m) {
                var run: Long = INF
                for (j in n - 2 downTo 0) {
                    run = min(run, entry[i][j + 1]) + grid[i][j]
                    next[i][j] = min(next[i][j], run)
                }
            }
            for (j in 0..<n) {
                var run: Long = INF
                for (i in 1..<m) {
                    run = min(run, entry[i - 1][j]) + grid[i][j]
                    next[i][j] = min(next[i][j], run)
                }
            }
            for (j in 0..<n) {
                var run: Long = INF
                for (i in m - 2 downTo 0) {
                    run = min(run, entry[i + 1][j]) + grid[i][j]
                    next[i][j] = min(next[i][j], run)
                }
            }
            entry = next
        }
        return if (entry[m - 1][n - 1] >= INF) -1 else entry[m - 1][n - 1].toInt()
    }

    companion object {
        private val INF = 1e15.toLong()
    }
}
