class Solution {
    val dirs = arrayOf(
        1 to 0,
        -1 to 0,
        0 to 1,
        0 to -1
    )

    fun orangesRotting(grid: Array<IntArray>): Int {
        var result = 0
        val rows = grid.size
        val cols = grid[0].size

        val q = ArrayDeque<Pair<IntArray, Int>>()

        for ((r, row) in grid.withIndex()) {
            for ((c, value) in row.withIndex()) {
                if (value == 2) {
                    q.addLast(intArrayOf(r, c) to 0)
                }
            }
        }

        while (q.isNotEmpty()) {
            val (curr, minutes) = q.removeFirst()

            for ((dr, dc) in dirs) {
                val nr = curr[0] + dr
                val nc = curr[1] + dc
                if (nr >= rows || nc >= cols || nr < 0 || nc < 0) continue
                if (grid[nr][nc] == 0 || grid[nr][nc] == 2) continue
                grid[nr][nc] = 2
                q.addLast(intArrayOf(nr, nc) to minutes + 1)
                result = maxOf(result, minutes + 1)
            }
        }

        for ((r, row) in grid.withIndex()) {
            for ((c, value) in row.withIndex()) {
                if (value == 1) {
                    return -1
                }
            }
        }

        return result
    }
}