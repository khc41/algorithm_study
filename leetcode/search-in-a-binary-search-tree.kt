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
        var curr = root
        while (curr != null) {
            curr = when {
                curr.`val` == `val` -> return curr
                `val` < curr.`val` -> curr.left
                else -> curr.right
            }
        }
        return null
    }
}