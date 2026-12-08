package g4001_4100.s4056_number_of_intersecting_interval_pairs_i

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun countIntersectingIntervals() {
        assertThat<Int>(
            Solution().countIntersectingIntervals(
                arrayOf<IntArray>(
                    intArrayOf(1, 2),
                    intArrayOf(2, 3),
                    intArrayOf(3, 4),
                ),
            ),
            equalTo<Int>(2),
        )
    }

    @Test
    fun countIntersectingIntervals2() {
        assertThat<Int>(
            Solution().countIntersectingIntervals(
                arrayOf<IntArray>(
                    intArrayOf(1, 5),
                    intArrayOf(2, 4),
                    intArrayOf(3, 6),
                ),
            ),
            equalTo<Int>(3),
        )
    }

    @Test
    fun countIntersectingIntervals3() {
        assertThat<Int>(
            Solution().countIntersectingIntervals(
                arrayOf<IntArray>(
                    intArrayOf(1, 2),
                    intArrayOf(3, 4),
                    intArrayOf(5, 6),
                ),
            ),
            equalTo<Int>(0),
        )
    }
}
