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
    fun deleteNode(root: TreeNode?, key: Int): TreeNode? {
        val node = root ?: return null

        return when {
            node.`val` > key -> {
                node.left = deleteNode(node.left, key)
                node
            }
            node.`val` < key -> {
                node.right = deleteNode(node.right, key)
                node
            }
            else -> {
                if (node.left == null) return node.right
                if (node.right == null) return node.left

                var candidate = node.right
                while (candidate?.left != null) {
                    candidate = candidate.left
                }
                node.`val` = candidate!!.`val`
                node.right = deleteNode(node.right, node.`val`)
                node
            }
        }
    }
}