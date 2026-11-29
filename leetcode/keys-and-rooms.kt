class Solution {
    fun canVisitAllRooms(rooms: List<List<Int>>): Boolean {
        val visited = BooleanArray(rooms.size)
        var visitedCount = 0

        fun dfs(curr: Int) {
            visited[curr] = true
            visitedCount++

            for (nextRoom in rooms[curr]) {
                if (!visited[nextRoom]) {
                    dfs(nextRoom)
                }
            }
        }

        dfs(0)
        return visitedCount == rooms.size
    }
}