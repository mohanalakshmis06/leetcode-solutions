/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root==null)
        return root;
        if(root==p||root==q)
        return root;
        TreeNode leftsearch=lowestCommonAncestor(root.left,p,q);
        TreeNode rightsearch=lowestCommonAncestor(root.right,p,q);
        if(leftsearch!=null&&rightsearch!=null)
        return root;
        else if(leftsearch==null)
        return rightsearch;
        return leftsearch;

    }
}
