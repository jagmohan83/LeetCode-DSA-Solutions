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
    int maxlength;
    public int longestZigZag(TreeNode root) {
        maxlength = 0;
        solve(root);
        return maxlength;

        
    }
    private int[] solve(TreeNode node){
        if(node==null){
            return new int[]{0,0};
        }
        int[] leftChild = solve(node.left);
        int[] rightChild = solve(node.right);
        int left = 0;
        int right = 0;
        
        if(node.left != null){
         left = 1+leftChild[1];
        }
        if(node.right != null){
         right = 1+ rightChild[0];
        }
        maxlength= Math.max(maxlength, Math.max(left,right));
        return new int[]{left,right};    
        }
}