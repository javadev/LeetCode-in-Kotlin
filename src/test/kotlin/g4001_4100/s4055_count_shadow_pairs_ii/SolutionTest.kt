package g4001_4100.s4055_count_shadow_pairs_ii

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun shadowPairs() {
        assertThat<Int>(Solution().shadowPairs(intArrayOf(3, 1, 4, 2, 5)), equalTo<Int>(5))
    }

    @Test
    fun shadowPairs2() {
        assertThat<Int>(Solution().shadowPairs(intArrayOf(6, 7, 8, 9)), equalTo<Int>(3))
    }
}
