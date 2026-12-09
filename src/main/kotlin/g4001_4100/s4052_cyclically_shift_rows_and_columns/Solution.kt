package g4001_4100.s4052_cyclically_shift_rows_and_columns

// #Easy #Array #Matrix #Simulation #Mid_Level #Weekly_Contest_519
// #2026_12_08_Time_1_ms_(100.00%)_Space_46.15_MB_(100.00%)

class Solution {
    fun cyclicShift(n: Int, grid: Array<IntArray>, rowShift: IntArray, colShift: IntArray): Array<IntArray> {
        for (i in rowShift.indices) {
            shiftRow(grid, i, rowShift[i] % n)
        }
        for (j in colShift.indices) {
            shiftCol(grid, j, colShift[j] % n)
        }
        return grid
    }

    private fun shiftRow(grid: Array<IntArray>, rowNum: Int, k: Int) {
        val n = grid[rowNum].size
        reverseRow(grid, rowNum, 0, n - 1)
        reverseRow(grid, rowNum, 0, n - k - 1)
        reverseRow(grid, rowNum, n - k, n - 1)
    }

    private fun reverseRow(grid: Array<IntArray>, rowNum: Int, st: Int, en: Int) {
        var st = st
        var en = en
        while (st < en) {
            val temp = grid[rowNum][st]
            grid[rowNum][st] = grid[rowNum][en]
            grid[rowNum][en] = temp
            st++
            en--
        }
    }

    private fun shiftCol(grid: Array<IntArray>, colNum: Int, k: Int) {
        reverseCol(grid, colNum, 0, grid.size - 1)
        reverseCol(grid, colNum, 0, grid.size - k - 1)
        reverseCol(grid, colNum, grid.size - k, grid.size - 1)
    }

    private fun reverseCol(grid: Array<IntArray>, colNum: Int, st: Int, en: Int) {
        var st = st
        var en = en
        while (st < en) {
            val temp = grid[st][colNum]
            grid[st][colNum] = grid[en][colNum]
            grid[en][colNum] = temp
            st++
            en--
        }
    }
}
