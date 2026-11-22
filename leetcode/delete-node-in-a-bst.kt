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
        return delete(root, key)
    }

    fun delete(node: TreeNode?, key: Int): TreeNode? {
        if (node == null) {
            return node
        }
        if (node.`val` > key) {
            node.left = delete(node.left, key)
            return node
        } else if (node.`val` < key) {
            node.right = delete(node.right, key)
            return node
        } else {
            if (node.left == null && node.right == null) return null
            if (node.left == null && node.right != null) return node.right
            if (node.left != null && node.right == null) return node.left

            var candidate = node.right
            while (candidate.left != null) {
                candidate = candidate.left
            }
            node.`val` = candidate.`val`
            node.right = delete(node.right, node.`val`)
            return node
        }
    }
}