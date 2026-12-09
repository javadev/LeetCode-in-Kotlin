package g4001_4100.s4065_rearrange_array_by_removing_distinct_values

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun rearrangeArray() {
        assertThat<IntArray>(
            Solution().rearrangeArray(intArrayOf(3, 1, 3, 2, 1, 3)),
            equalTo<IntArray>(intArrayOf(1, 2, 3, 1, 3, 3)),
        )
    }

    @Test
    fun rearrangeArray2() {
        assertThat<IntArray>(
            Solution().rearrangeArray(intArrayOf(7, 7, 4, 4, 4)),
            equalTo<IntArray>(intArrayOf(4, 7, 4, 7, 4)),
        )
    }
}
