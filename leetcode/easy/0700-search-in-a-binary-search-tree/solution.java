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
    public TreeNode searchBST(TreeNode root, int val) {
        //base condition
        if(root==null)return null;
        if(root.val == val) return root;

        if(val > root.val){
            //move to right;
            return searchBST(root.right,val);
        }else if(val<root.val){
            //move to left
            return searchBST(root.left,val);
        }
        // searchBST(root,val);
        return null;
    }
}