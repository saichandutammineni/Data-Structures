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
    private boolean dfs(TreeNode root, int t, int sum){
        if(root==null){
            return false;
        }
        sum+=root.val;
        if(root.left==null && root.right==null && sum==t){
            return true;
        }

        if(dfs(root.left, t, sum) || dfs(root.right, t, sum)){
            return true;
        }

        // sum-=root.val;
        return false;
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return dfs(root, targetSum, 0);

    }
}