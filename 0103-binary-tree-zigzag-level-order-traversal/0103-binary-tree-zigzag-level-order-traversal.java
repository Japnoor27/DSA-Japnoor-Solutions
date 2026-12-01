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
        Queue<TreeNode> q=new LinkedList<>();
        boolean flag=true;
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null) return ans;
        q.add(root);
        while(!q.isEmpty()){
            List<Integer> list=new ArrayList<>();
            int size=q.size();
            while(size>0){
           TreeNode curr=q.remove();
list.add(curr.val);
if(curr.left!=null)q.add(curr.left);
if(curr.right!=null) q.add(curr.right);
size--;
            }
            if(!flag) Collections.reverse(list);
            ans.add(list);

            flag=!flag;
        }
        return ans;
    }
}