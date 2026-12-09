package g4001_4100.s4068_maximize_meeting_earnings_with_idle_gaps

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun maxEarnings() {
        assertThat<Long>(
            Solution().maxEarnings(
                arrayOf<IntArray>(
                    intArrayOf(2, 5, 4),
                    intArrayOf(6, 8, 3),
                ),
            ),
            equalTo<Long>(8L),
        )
    }

    @Test
    fun maxEarnings2() {
        assertThat<Long>(
            Solution().maxEarnings(arrayOf<IntArray>(intArrayOf(3, 5, 4), intArrayOf(4, 7, 8), intArrayOf(8, 10, 3))),
            equalTo<Long>(12L),
        )
    }

    @Test
    fun maxEarnings3() {
        assertThat<Long>(
            Solution().maxEarnings(arrayOf<IntArray>(intArrayOf(1, 2, 2), intArrayOf(4, 5, 2), intArrayOf(7, 9, 3))),
            equalTo<Long>(11L),
        )
    }
}
