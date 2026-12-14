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
    public String preorder(TreeNode root){
        if(root==null){
            return "#";
        }
        return root.val+","+preorder(root.left)+","+preorder(root.right);
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        String s1=preorder(p);
        String s2=preorder(q);
        return s1.equals(s2);
    }
}