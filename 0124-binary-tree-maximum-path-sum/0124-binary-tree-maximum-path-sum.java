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
    int maxsum;
    public int maxPathSum(TreeNode root) {
        maxsum = Integer.MIN_VALUE;
        gain(root);
        return maxsum;
    }
    private int gain(TreeNode node){
        if(node ==null){
            return 0;
        }
        int leftGain = Math.max(0,gain(node.left));
        int rightGain = Math.max(0,gain(node.right));
        maxsum = Math.max(maxsum,node.val+leftGain + rightGain);
        return node.val+Math.max(leftGain, rightGain);
    }
        
    }
