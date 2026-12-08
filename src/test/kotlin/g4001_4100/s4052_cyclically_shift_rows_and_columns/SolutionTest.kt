package g4001_4100.s4052_cyclically_shift_rows_and_columns

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun cyclicShift() {
        assertThat<Array<IntArray>>(
            Solution()
                .cyclicShift(
                    2,
                    arrayOf<IntArray>(intArrayOf(1, 2), intArrayOf(3, 4)),
                    intArrayOf(1, 0),
                    intArrayOf(0, 1),
                ),
            equalTo<Array<IntArray>>(arrayOf<IntArray>(intArrayOf(2, 4), intArrayOf(3, 1))),
        )
    }

    @Test
    fun cyclicShift2() {
        assertThat<Array<IntArray>>(
            Solution()
                .cyclicShift(
                    3,
                    arrayOf<IntArray>(intArrayOf(1, 2, 3), intArrayOf(4, 5, 6), intArrayOf(7, 8, 9)),
                    intArrayOf(1, 2, 0),
                    intArrayOf(2, 2, 1),
                ),
            equalTo<Array<IntArray>>(
                arrayOf<IntArray>(
                    intArrayOf(7, 8, 5),
                    intArrayOf(2, 3, 9),
                    intArrayOf(6, 4, 1),
                ),
            ),
        )
    }
}
