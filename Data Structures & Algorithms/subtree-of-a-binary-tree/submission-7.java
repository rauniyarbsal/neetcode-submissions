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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        StringBuilder sb1 = find(root, new StringBuilder());
        StringBuilder sb2 = find(subRoot, new StringBuilder());

        return (sb1.toString().contains(sb2.toString()));
    }

    public StringBuilder find(TreeNode root, StringBuilder sb){
        if(root == null){
           return sb.append("#null");

        }

        sb.append("^").append(root.val);
        find(root.left, sb);
        find(root.right, sb);

        return sb;
    }
}
