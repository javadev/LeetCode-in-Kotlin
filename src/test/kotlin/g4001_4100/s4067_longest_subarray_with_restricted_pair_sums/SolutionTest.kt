package g4001_4100.s4067_longest_subarray_with_restricted_pair_sums

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun maxSubarray() {
        assertThat<Int>(
            Solution().maxSubarray(intArrayOf(2, 3, 5, 3, 2, 1)),
            equalTo<Int>(3),
        )
    }

    @Test
    fun maxSubarray2() {
        assertThat<Int>(Solution().maxSubarray(intArrayOf(3, 4, 5, 6)), equalTo<Int>(4))
    }
}
