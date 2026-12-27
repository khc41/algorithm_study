class Solution {
    val dirs = arrayOf(
        1 to 0,
        -1 to 0,
        0 to 1,
        0 to -1
    )

    fun nearestExit(maze: Array<CharArray>, entrance: IntArray): Int {

        val rows = maze.size
        val cols = maze[0].size

        val visited = Array(rows) { BooleanArray(cols) }

        val q = ArrayDeque<Pair<IntArray, Int>>()
        q.addFirst(entrance to 0)
        visited[entrance[0]][entrance[1]] = true

        while (q.isNotEmpty()) {
            val (curr, step) = q.removeLast()
            for ((dr, dc) in dirs) {
                val nr = curr[0] + dr
                val nc = curr[1] + dc
                if (nr >= rows || nc >= cols || nr < 0 || nc < 0) continue
                if (visited[nr][nc] || maze[nr][nc] == '+') continue
                if (nr == 0 || nc == 0 || nr == rows - 1 || nc == cols - 1) return step + 1
                visited[nr][nc] = true
                q.addFirst(intArrayOf(nr, nc) to step + 1)
            }
        }
        return -1
    }
}