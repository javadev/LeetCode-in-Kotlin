package g4001_4100.s4054_count_shadow_pairs_i

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun shadowPairs() {
        assertThat<Long>(
            Solution().shadowPairs(intArrayOf(3, 1, 4, 1, 5)),
            equalTo<Long>(3L),
        )
    }

    @Test
    fun shadowPairs2() {
        assertThat<Long>(
            Solution().shadowPairs(intArrayOf(6, 7, 6, 6, 7)),
            equalTo<Long>(4L),
        )
    }

    @Test
    fun shadowPairs3() {
        assertThat<Long>(Solution().shadowPairs(intArrayOf(1, 2, 3, 4)), equalTo<Long>(6L))
    }
}
