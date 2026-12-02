class Solution {
    fun findCircleNum(isConnected: Array<IntArray>): Int {

        val visited = BooleanArray(isConnected.size)
        var result = 0

        fun dfs(curr: Int) {
            visited[curr] = true

            for (next in isConnected[curr].indices) {
                if (!visited[next] && isConnected[curr][next] == 1) {
                    dfs(next)
                }
            }
        }

        for (i in isConnected.indices) {
            if (!visited[i]) {
                dfs(i)
                result++
            }
        }
        return result
    }
}