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
    public int maxLevelSum(TreeNode root) {
        Queue <TreeNode> q=new LinkedList<>();
        if(root==null) return 0;
          int max=Integer.MIN_VALUE;
          q.add(root);
          int level=1;
          int ans=1;
while(!q.isEmpty()){
    int size=q.size();
    int sum=0;
    while(size>0){
        TreeNode curr=q.remove();
        if(curr.left!=null) q.add(curr.left);
        if(curr.right!=null) q.add(curr.right);
        sum+=curr.val;
        size--;
       
    }
    if(sum>max){
        max=sum;
        ans=level;
    }
    level++;
}
return ans;
    }
}