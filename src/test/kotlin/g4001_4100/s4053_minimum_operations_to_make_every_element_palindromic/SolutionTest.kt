package g4001_4100.s4053_minimum_operations_to_make_every_element_palindromic

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun minOperations() {
        assertThat<Long>(
            Solution().minOperations(intArrayOf(10, 12, 14, 16)),
            equalTo<Long>(9L),
        )
    }

    @Test
    fun minOperations2() {
        assertThat<Long>(
            Solution().minOperations(intArrayOf(9, 10, 11, 10)),
            equalTo<Long>(2L),
        )
    }

    @Test
    fun minOperations3() {
        assertThat<Long>(Solution().minOperations(intArrayOf(125)), equalTo<Long>(2L))
    }
}
