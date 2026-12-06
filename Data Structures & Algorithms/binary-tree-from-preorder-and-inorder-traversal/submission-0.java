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
    private int preIdx;
    private int[] preorder;
    private Map<Integer, Integer> inIdx = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        this.preIdx = 0;
        this.preorder = preorder;
        for(int i = 0; i < inorder.length; i++) {
            inIdx.put(inorder[i], i);
        }

        return build(0, inorder.length-1);
        
    }


    private TreeNode build(int inL, int inR) {

        if(inL > inR) {
            return null;
        }

        int rootVal = preorder[preIdx++];
        TreeNode node = new TreeNode(rootVal);

        int mid = inIdx.get(rootVal);

        node.left = build(inL, mid-1);
        node.right = build(mid+1, inR);

        return node;
    }
}
