package g4001_4100.s4061_minimum_queen_moves_to_reach_target

import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.MatcherAssert.assertThat
import org.junit.jupiter.api.Test

internal class SolutionTest {
    @Test
    fun minQueenMoves() {
        assertThat<Int>(
            Solution().minQueenMoves(intArrayOf(8, 1), intArrayOf(1, 8)),
            equalTo<Int>(1),
        )
    }

    @Test
    fun minQueenMoves2() {
        assertThat<Int>(
            Solution().minQueenMoves(intArrayOf(4, 2), intArrayOf(1, 3)),
            equalTo<Int>(2),
        )
    }

    @Test
    fun minQueenMoves3() {
        assertThat<Int>(
            Solution().minQueenMoves(intArrayOf(1, 1), intArrayOf(1, 1)),
            equalTo<Int>(0),
        )
    }
}
