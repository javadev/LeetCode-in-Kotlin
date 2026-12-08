package g4001_4100.s4064_longest_subarray_divisible_by_k_with_at_most_one_negation_ii

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun longestSubarray() {
        assertThat<Int>(
            Solution().longestSubarray(intArrayOf(4, 1, 2), 3),
            equalTo<Int>(3),
        )
    }

    @Test
    fun longestSubarray2() {
        assertThat<Int>(
            Solution().longestSubarray(intArrayOf(5, 3, 4), 7),
            equalTo<Int>(2),
        )
    }

    @Test
    fun longestSubarray3() {
        assertThat<Int>(
            Solution().longestSubarray(intArrayOf(2, 2, 5), 6),
            equalTo<Int>(2),
        )
    }
}
