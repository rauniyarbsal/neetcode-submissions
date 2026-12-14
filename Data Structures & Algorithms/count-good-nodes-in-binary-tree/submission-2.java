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
    private int count = 0;

    public int goodNodes(TreeNode root) {

        countGoodNode(root, Integer.MIN_VALUE);

        return count;
    }

    public void countGoodNode(TreeNode root, int maxVal){
        if(root == null) return;

        if(root.val >= maxVal){
            maxVal = root.val;
            count++;

        }

        countGoodNode(root.left, maxVal);
        countGoodNode(root.right, maxVal);
    }
}
