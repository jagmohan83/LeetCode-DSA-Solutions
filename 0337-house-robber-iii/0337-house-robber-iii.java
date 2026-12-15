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
    public int rob(TreeNode root) {
        int[] result = solve(root);
        return Math.max(result[0],result[1]);
    }
    public int[] solve(TreeNode node){
        if(node == null){
            return new int[]{0,0};
        }
        int[] left = solve(node.left);
        int[] right = solve(node.right);
        int leftrob = left[0];
        int rightrob = right[0];
        int leftnotrob = left[1];
        int rightnotrob = right[1];
        int rob = node.val+leftnotrob + rightnotrob;
        int notrob = Math.max(leftrob,leftnotrob)+ Math.max(rightrob, rightnotrob);
        return new int[]{rob, notrob};
    }
        
    }
