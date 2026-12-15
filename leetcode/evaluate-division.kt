class Solution {
    fun calcEquation(equations: List<List<String>>, values: DoubleArray, queries: List<List<String>>): DoubleArray {
        val graph = HashMap<String, MutableList<Pair<String, Double>>>()

        for (i in equations.indices) {
            val (a, b) = equations[i]
            graph.getOrPut(a) { mutableListOf() }.add(b to values[i])
            graph.getOrPut(b) { mutableListOf() }.add(a to 1 / values[i])
        }

        val result = mutableListOf<Double>()
        val visited = HashSet<String>()

        fun dfs(from: String, to: String): Double {
            if (from == to) {
                return 1.0
            }
            visited.add(from)

            for ((next, value) in graph[from]!!) {
                if (!visited.contains(next)) {
                    val subResult = dfs(next, to)
                    if (subResult != -1.0) {
                        return subResult * value
                    }
                }
            }
            return -1.0
        }

        for ((a, b) in queries) {
            if (!graph.containsKey(a) || !graph.containsKey(b)) {
                result.add(-1.0)
                continue
            }
            if (a == b) {
                result.add(1.0)
                continue
            }
            result.add(dfs(a, b))
            visited.clear()
        }

        return result.toDoubleArray()
    }
}