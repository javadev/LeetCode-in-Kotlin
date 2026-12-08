package g4001_4100.s4050_minimum_days_to_score_exactly_n_points

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun minDays() {
        assertThat<Int>(Solution().minDays(2), equalTo<Int>(3))
    }

    @Test
    fun minDays2() {
        assertThat<Int>(Solution().minDays(9), equalTo<Int>(6))
    }

    @Test
    fun minDays3() {
        assertThat<Int>(Solution().minDays(12), equalTo<Int>(7))
    }
}
