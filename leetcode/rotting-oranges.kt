class Solution {
    val dirs = arrayOf(
        1 to 0,
        -1 to 0,
        0 to 1,
        0 to -1
    )

    fun orangesRotting(grid: Array<IntArray>): Int {
        var freshCount = 0
        var result = 0
        val rows = grid.size
        val cols = grid[0].size

        val q = ArrayDeque<Triple<Int, Int, Int>>()

        for ((r, row) in grid.withIndex()) {
            for ((c, value) in row.withIndex()) {
                if (value == 2) {
                    q.addLast(Triple(r, c, 0))
                } else if (value == 1) {
                    freshCount++
                }
            }
        }

        while (q.isNotEmpty()) {
            val (r, c, minutes) = q.removeFirst()

            for ((dr, dc) in dirs) {
                val nr = r + dr
                val nc = c + dc
                if (nr >= rows || nc >= cols || nr < 0 || nc < 0) continue
                if (grid[nr][nc] == 0 || grid[nr][nc] == 2) continue
                grid[nr][nc] = 2
                q.addLast(Triple(nr, nc, minutes + 1))
                result = maxOf(result, minutes + 1)
                freshCount--
            }
        }

        return if (freshCount == 0) result else -1
    }
}