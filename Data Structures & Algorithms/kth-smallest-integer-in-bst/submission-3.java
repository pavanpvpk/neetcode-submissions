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
    int count = 0, answer = 0;
    public int kthSmallest(TreeNode root, int k) {
        count = k;
        dfs(root);
        return answer;
    }

    private void dfs(TreeNode root) {
        if(root == null) {
            return;
        }

        dfs(root.left);
        if(count <= 0) {
            return;
        }
        count--;
        
        if(count == 0) {
            answer = root.val;
            return;
        }
        dfs(root.right);
    }
}
