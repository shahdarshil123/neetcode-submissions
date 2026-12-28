/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    int result = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        this.dfs(root);
        return this.result;
    }

    private int dfs(TreeNode node){
        if(node == null){
            return 0;
        }
        int left = this.dfs(node.left);
        int right = this.dfs(node.right);
        this.result = Math.max(left + right, this.result);
        return 1 + Math.max(left, right);
    }
}
