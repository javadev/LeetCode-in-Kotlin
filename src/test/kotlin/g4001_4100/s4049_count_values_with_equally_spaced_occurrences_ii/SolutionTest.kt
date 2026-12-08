package g4001_4100.s4049_count_values_with_equally_spaced_occurrences_ii

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun countSpecialIntegers() {
        assertThat<Int>(
            Solution().countSpecialIntegers(intArrayOf(1, 8, 1, 5, 1, 5, 8, 5)),
            equalTo<Int>(2),
        )
    }

    @Test
    fun countSpecialIntegers2() {
        assertThat<Int>(
            Solution().countSpecialIntegers(intArrayOf(8, 8, 8, 8)),
            equalTo<Int>(1),
        )
    }

    @Test
    fun countSpecialIntegers3() {
        assertThat<Int>(
            Solution().countSpecialIntegers(intArrayOf(8, 6, 6, 8, 8)),
            equalTo<Int>(0),
        )
    }
}
