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
    fun searchBST(root: TreeNode?, `val`: Int): TreeNode? {
        if (root == null) {
            return root
        }
        val q = ArrayDeque<TreeNode>()
        q.addFirst(root)
        while (q.isNotEmpty()) {
            val curr = q.removeLast()
            if (curr.`val` == `val`) {
                return curr
            }
            curr.left?.let { q.addFirst(it) }
            curr.right?.let { q.addFirst(it) }
        }
        return null
    }
}