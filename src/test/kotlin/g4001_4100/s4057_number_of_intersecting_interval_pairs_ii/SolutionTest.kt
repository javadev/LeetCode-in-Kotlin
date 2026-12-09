package g4001_4100.s4057_number_of_intersecting_interval_pairs_ii

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun countIntersectingIntervals() {
        assertThat<Long>(
            Solution().countIntersectingIntervals(
                arrayOf<IntArray>(
                    intArrayOf(1, 2),
                    intArrayOf(2, 3),
                    intArrayOf(3, 4),
                ),
            ),
            equalTo<Long>(2L),
        )
    }

    @Test
    fun countIntersectingIntervals2() {
        assertThat<Long>(
            Solution().countIntersectingIntervals(
                arrayOf<IntArray>(
                    intArrayOf(1, 5),
                    intArrayOf(2, 4),
                    intArrayOf(3, 6),
                ),
            ),
            equalTo<Long>(3L),
        )
    }

    @Test
    fun countIntersectingIntervals3() {
        assertThat<Long>(
            Solution().countIntersectingIntervals(
                arrayOf<IntArray>(
                    intArrayOf(1, 2),
                    intArrayOf(3, 4),
                    intArrayOf(5, 6),
                ),
            ),
            equalTo<Long>(0L),
        )
    }
}
