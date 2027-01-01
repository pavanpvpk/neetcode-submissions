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
    private int k, count = 0;
    int answer = 0;
    public int kthSmallest(TreeNode root, int k) {
        this.k = k;
        dfs(root);
        return answer;
    }

    private void dfs(TreeNode root) {
        if(root == null) {
            return;
        }

        dfs(root.left);
        count++;

        if(count > k) {
            return;
        }
         if(count == k) {
            answer = root.val;
            return;
        }
        dfs(root.right);

       
    }
}
