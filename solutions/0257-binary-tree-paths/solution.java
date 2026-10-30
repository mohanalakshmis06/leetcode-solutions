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
    public void dfs(TreeNode root,List<String> path,List<String> res)
    {
        if(root==null)
        return;
        if(root.left==null && root.right==null)
        {
            res.add(String.join("",path)+root.val);
            return;
        }
        path.add(root.val+"->");
        dfs(root.left,path,res);
        dfs(root.right,path,res);
        path.remove(path.size()-1);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> res=new ArrayList<>();
        dfs(root,new ArrayList<>(),res);
        return res;

    }

}
