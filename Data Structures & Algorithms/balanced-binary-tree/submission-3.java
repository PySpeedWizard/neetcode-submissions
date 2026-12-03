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
    
    // public boolean isBalanced(TreeNode root) {
    //     if(root == null) return true;
    //     int left = height(root.left);
    //     int right = height(root.right);

    //     if(Math.abs(left - right) > 1) return false;

        
    //     return isBalanced(root.left) && isBalanced(root.right);
        
        

    // }
    // public int height(TreeNode node){
    //     if(node == null) return 0;
    //     int left = height(node.left) +1 ;
    //     int right = height(node.right) + 1;
    //     return Math.max(left,right);
    // } 


    public boolean isBalanced(TreeNode root) {
       return helper(root)[0] ==1;
    }
    public int[] helper(TreeNode root){
        if(root == null){
            return new int[]{1,0};
        }

        int[] left = helper(root.left);
        int[] right = helper(root.right);

        boolean balance = (left[0] == 1  && right[0] ==1) && (Math.abs(left[1] - right[1]) <=1);

        int height = 1+ Math.max(left[1],right[1]);
        return new int[]{ balance ? 1 : 0, height };
    }
}
