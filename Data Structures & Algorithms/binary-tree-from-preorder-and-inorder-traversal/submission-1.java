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
    private Map<Integer, Integer> map = new HashMap<>();
    private int preIdx = 0;
    private int[] preorder;
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        if(preorder == null || inorder == null) {
            return null;
        }

        this.preorder = preorder;

        for(int i = 0; i < inorder.length; i++){
            this.map.put(inorder[i], i);
        }

        return build(0, inorder.length-1);
    }

    private TreeNode build(int inL, int inR) {
        if(inL > inR) {
            return null;
        }

        int rootVal = preorder[preIdx++];
        TreeNode node = new TreeNode(rootVal);

        int mid = map.get(rootVal);


        node.left = build(inL, mid-1);
        node.right = build(mid+1, inR);

        return node;

    }
}
