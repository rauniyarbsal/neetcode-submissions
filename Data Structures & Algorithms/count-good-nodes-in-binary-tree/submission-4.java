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
    private int countGood = 0;

    public int goodNodes(TreeNode root) {
        
        preOrder(root, root.val);

        return countGood;
    }

    public void preOrder(TreeNode root, int maxSoFar){
        if(root == null) return;

        maxSoFar = Math.max(root.val, maxSoFar);

        if(root.val >= maxSoFar){
            countGood++;

        }

        preOrder(root.left, maxSoFar);
        preOrder(root.right, maxSoFar);

    }


}
