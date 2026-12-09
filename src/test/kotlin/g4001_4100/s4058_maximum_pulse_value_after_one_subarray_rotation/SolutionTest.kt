package g4001_4100.s4058_maximum_pulse_value_after_one_subarray_rotation

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun maxValue() {
        assertThat<Long>(Solution().maxValue(intArrayOf(1, 5, 2)), equalTo<Long>(6L))
    }

    @Test
    fun maxValue2() {
        assertThat<Long>(Solution().maxValue(intArrayOf(6, 4, 3)), equalTo<Long>(7L))
    }

    @Test
    fun maxValue3() {
        assertThat<Long>(Solution().maxValue(intArrayOf(9, 7)), equalTo<Long>(2L))
    }
}
