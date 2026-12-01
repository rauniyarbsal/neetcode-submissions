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

        String sb1 = find(root);
        String sb2 = find(subRoot);

        return (sb1.contains(sb2));
    }

    public String find(TreeNode root){
        if(root == null) return "#null";

        StringBuilder sb = new StringBuilder();

        sb.append("^").append(Integer.toString(root.val));
        sb.append(find(root.left));
        sb.append(find(root.right));

        return sb.toString();
    }
}
