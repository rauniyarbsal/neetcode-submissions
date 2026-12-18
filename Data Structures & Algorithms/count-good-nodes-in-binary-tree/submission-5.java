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

    public int goodNodes(TreeNode root) {
        
        return preOrder(root, root.val);
    }

    public int preOrder(TreeNode root, int maxSoFar){
        if(root == null) return 0;
        
        int currentGood = (root.val >= maxSoFar) ? 1: 0;

        maxSoFar = Math.max(root.val, maxSoFar);

        int left = preOrder(root.left, maxSoFar);
        int right = preOrder(root.right, maxSoFar);

        return currentGood + left + right;

    }


}
