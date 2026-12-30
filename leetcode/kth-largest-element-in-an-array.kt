class Solution {
    fun findKthLargest(nums: IntArray, k: Int): Int {
        val pq = PriorityQueue<Int>(compareByDescending { it })
        pq.addAll(nums.toList())
        repeat(k - 1) {
            pq.poll()
        }
        return pq.peek()
    }
}