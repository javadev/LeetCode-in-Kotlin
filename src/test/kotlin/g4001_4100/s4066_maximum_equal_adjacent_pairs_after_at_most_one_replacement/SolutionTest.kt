package g4001_4100.s4066_maximum_equal_adjacent_pairs_after_at_most_one_replacement

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun maxEqualAdjacentPairs() {
        assertThat<Int>(
            Solution().maxEqualAdjacentPairs(intArrayOf(1, 2, 3, 2)),
            equalTo<Int>(2),
        )
    }

    @Test
    fun maxEqualAdjacentPairs2() {
        assertThat<Int>(
            Solution().maxEqualAdjacentPairs(intArrayOf(1, 2, 1, 2, 1)),
            equalTo<Int>(4),
        )
    }

    @Test
    fun maxEqualAdjacentPairs3() {
        assertThat<Int>(
            Solution().maxEqualAdjacentPairs(intArrayOf(1, 1, 1)),
            equalTo<Int>(2),
        )
    }
}
