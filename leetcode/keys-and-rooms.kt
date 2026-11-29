class Solution {
    fun canVisitAllRooms(rooms: List<List<Int>>): Boolean {
        val q = ArrayDeque<Int>()
        val s = mutableSetOf<Int>()
        for (i in rooms[0]) {
            q.addFirst(i)
            s.add(0)
        }
        while (q.isNotEmpty()) {
            val curr = q.removeLast()
            if (!s.contains(curr)) {
                s.add(curr)
                for (i in rooms[curr]) {
                    q.addFirst(i)
                }
            }
        }
        return rooms.size == s.size
    }
}