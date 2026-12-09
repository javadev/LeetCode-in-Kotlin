package g4001_4100.s4062_transform_array_using_pair_operations

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun canTransform() {
        assertThat<Boolean>(
            Solution().canTransform(intArrayOf(1, 2, 3), intArrayOf(0, 2, 4)),
            equalTo<Boolean>(true),
        )
    }

    @Test
    fun canTransform2() {
        assertThat<Boolean>(
            Solution().canTransform(intArrayOf(-5, -5), intArrayOf(-15, 5)),
            equalTo<Boolean>(true),
        )
    }

    @Test
    fun canTransform3() {
        assertThat<Boolean>(
            Solution().canTransform(intArrayOf(1, 2, 1), intArrayOf(0, 2, 5)),
            equalTo<Boolean>(false),
        )
    }
}
