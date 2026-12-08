package g4001_4100.s4059_lexicographically_largest_power_array

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun largestPower() {
        assertThat<IntArray>(
            Solution().largestPower(intArrayOf(7, 5)),
            equalTo<IntArray>(intArrayOf(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 1, 2)),
        )
    }

    @Test
    fun largestPower2() {
        assertThat<IntArray>(
            Solution().largestPower(intArrayOf(3, 1, 7)),
            equalTo<IntArray>(intArrayOf(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3)),
        )
    }
}
