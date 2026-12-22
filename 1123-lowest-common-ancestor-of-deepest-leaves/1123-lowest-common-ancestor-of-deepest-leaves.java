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
    class Result{
        int height;
        TreeNode lca;
        Result(int height, TreeNode lca){

        
        this.height= height;
        this.lca= lca;
        }
    }
    private Result solve(TreeNode node){
        if(node==null){
            return new Result(0,null);
        }
        Result left = solve(node.left);
        Result right = solve(node.right);
        
        if(left.height> right.height){
            return new Result(left.height+1, left.lca);
        }
        else if(right.height>left.height){
            return new Result(right.height+1, right.lca);
        }else{
            return new Result(left.height+1,node);

        }
    }
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        return solve(root).lca;
    }
}