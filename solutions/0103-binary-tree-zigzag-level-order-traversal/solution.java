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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result=new ArrayList<>();
        if (root==null)
        return result;
        Queue<TreeNode> queue=new LinkedList<>();
        queue.add(root);
        boolean lefttoright=true;
        while(!queue.isEmpty())
        {
            int levelsize=queue.size();
            LinkedList<Integer> currentlevelList=new LinkedList<>();
            for(int i=0;i<levelsize;i++)
            {
                TreeNode x=queue.poll();
                if(lefttoright)
                {
                    currentlevelList.addLast(x.val);
                }
                else
                {
                    currentlevelList.addFirst(x.val);
                }
                if(x.left!=null)
                queue.add(x.left);
                if(x.right!=null)
                queue.add(x.right);

            }
            result.add(currentlevelList);
            lefttoright=!lefttoright;
        }
        return result;
    }
}
