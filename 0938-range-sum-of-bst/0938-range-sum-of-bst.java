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
    private int dfs(TreeNode root, int low, int high){
        if(root==null){
            return 0;
        }

        return (root.val<=high && root.val>=low ? root.val : 0) + dfs(root.left, low, high) + dfs(root.right, low, high);
    }
    public int rangeSumBST(TreeNode root, int low, int high) {
        return dfs(root, low , high);
    }
}