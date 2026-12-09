package g4001_4100.s4051_count_subarrays_with_distant_sums

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun distantSubarrays() {
        assertThat<Long>(
            Solution().distantSubarrays(intArrayOf(1, 2, 1), 4L, 1),
            equalTo<Long>(5L),
        )
    }

    @Test
    fun distantSubarrays2() {
        assertThat<Long>(
            Solution().distantSubarrays(intArrayOf(2, -1, 3), 2L, 2),
            equalTo<Long>(2L),
        )
    }

    @Test
    fun distantSubarrays3() {
        assertThat<Long>(
            Solution().distantSubarrays(intArrayOf(-3, 1, 2), 0L, 3),
            equalTo<Long>(2L),
        )
    }
}
