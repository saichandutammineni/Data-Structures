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
    int resultMax=Integer.MIN_VALUE;
    private int findmax(TreeNode root){
        if(root==null){
            return 0;
        }
        int lmax=0, rmax=0;
        if(root.left!=null)
        lmax=Math.max(lmax, findmax(root.left));

        if(root.right!=null)
        rmax=Math.max(rmax, findmax(root.right));
        
        // int temp=Math.max(, Math.max(lmax, rmax));
        resultMax=Math.max(resultMax, lmax+root.val+rmax);
        return root.val + Math.max(lmax, rmax);
        
    }
    public int maxPathSum(TreeNode root) {
        resultMax=root.val;
        return Math.max(findmax(root), resultMax);
    }
}