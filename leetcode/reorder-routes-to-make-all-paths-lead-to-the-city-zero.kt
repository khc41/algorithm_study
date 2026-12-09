class Solution {
    fun minReorder(n: Int, connections: Array<IntArray>): Int {
        val graph = Array(n) { mutableListOf<Pair<Int, Int>>() }
        var result = 0

        for ((from, to) in connections) {
            graph[from].add(Pair(to, 1))
            graph[to].add(Pair(from, 0))
        }

        val visited = BooleanArray(n)

        fun dfs(city: Int) {
            visited[city] = true

            for ((next, cost) in graph[city]) {
                if (!visited[next]) {
                    result += cost
                    dfs(next)
                }
            }
        }

        dfs(0)

        return result
    }
}