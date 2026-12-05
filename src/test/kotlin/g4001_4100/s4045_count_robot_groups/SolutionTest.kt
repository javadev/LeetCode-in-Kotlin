package g4001_4100.s4045_count_robot_groups

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun countGroups() {
        assertThat(
            Solution().countGroups(intArrayOf(1, 5, 6, 20), intArrayOf(4, 3, 2, 3), 1),
            equalTo(2),
        )
    }

    @Test
    fun countGroups2() {
        assertThat(
            Solution().countGroups(intArrayOf(1, 5, 9), intArrayOf(3, 2, 2), 2),
            equalTo(2),
        )
    }

    @Test
    fun countGroups3() {
        assertThat(Solution().countGroups(intArrayOf(9), intArrayOf(8), 5), equalTo(1))
    }
}
