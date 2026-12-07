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
    int res = 0;
    public int countDominant(TreeNode root){
        if(root == null)
            return 0;
        int left = countDominant(root.left);
        int right = countDominant(root.right);
        if(root.val >= left && root.val >= right){
            res++;
        }
        return Math.max(left, Math.max(right, root.val));
    }
    public int countDominantNodes(TreeNode root) {
        countDominant(root);
        return res;
    }
}