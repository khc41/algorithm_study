class Solution {
    fun findKthLargest(nums: IntArray, k: Int): Int {
        val pq = PriorityQueue<Int>()
        for (num in nums) {
            pq.add(num)
            if (pq.size > k) pq.poll()
        }
        return pq.peek()
    }
}