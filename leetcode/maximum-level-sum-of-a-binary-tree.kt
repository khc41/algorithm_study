/**
 * Example:
 * var ti = TreeNode(5)
 * var v = ti.`val`
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */
class Solution {
    fun maxLevelSum(root: TreeNode?): Int {
        var sum = 0
        var result = 1
        var maxValue = Int.MIN_VALUE
        var curDepth = 1
        val q = ArrayDeque<Pair<TreeNode, Int>>()
        q.addFirst(root!! to 1)

        while (q.isNotEmpty()) {
            val (node, depth) = q.removeLast()

            if (curDepth < depth) {
                if (sum > maxValue) {
                    maxValue = sum
                    result = curDepth
                }
                sum = 0
                curDepth++
            }

            sum += node.`val`

            node.left?.let { q.addFirst(it to depth + 1) }
            node.right?.let { q.addFirst(it to depth + 1) }
        }
        return if (sum > maxValue) curDepth++ else result
    }
}