package g4001_4100.s4046_minimum_cost_path_with_at_most_k_turns

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun minCost() {
        assertThat(Solution().minCost(arrayOf<IntArray>(intArrayOf(2, 7, 3), intArrayOf(1, 4, 5)), 1), equalTo(12))
    }

    @Test
    fun minCost2() {
        assertThat(
            Solution().minCost(arrayOf<IntArray>(intArrayOf(4, 1, 9), intArrayOf(3, 2, 5), intArrayOf(4, 8, 6)), 2),
            equalTo(20),
        )
    }

    @Test
    fun minCost3() {
        assertThat(Solution().minCost(arrayOf<IntArray>(intArrayOf(1, 9), intArrayOf(3, 4)), 0), equalTo(-1))
    }

    @Test
    fun minCost4() {
        assertThat(Solution().minCost(arrayOf<IntArray>(intArrayOf(1)), 0), equalTo(1))
    }
}
