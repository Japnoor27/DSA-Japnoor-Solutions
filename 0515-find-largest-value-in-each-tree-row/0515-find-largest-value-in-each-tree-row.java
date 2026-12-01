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
    public List<Integer> largestValues(TreeNode root) {
        List <Integer> ans=new ArrayList<>();
        Queue <TreeNode> q=new LinkedList<>();
        if(root==null) return ans;
        q.add(root);
        while(!q.isEmpty()){
int size=q.size();
int max=Integer.MIN_VALUE;
while(size>0){
    TreeNode curr=q.remove();
    
    if(curr.left!=null) q.add(curr.left);
    if(curr.right!=null) q.add(curr.right);
    max=Math.max(max,curr.val);
    size--;
}
ans.add(max);
        }
return ans;
    }
}