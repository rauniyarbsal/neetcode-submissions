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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root == null) return "";

        Queue<TreeNode> q = new LinkedList<>();

        StringBuilder sb = new StringBuilder();

        q.offer(root);

        while(!q.isEmpty()){
            TreeNode node = q.poll();

            if(node == null){
                sb.append("null,");
                continue;
            }

            sb.append(node.val).append(",");

            q.offer(node.left);
            q.offer(node.right);

        }
        
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data.length() == 0) return null;

        String []values = data.split(",");

        TreeNode root = new TreeNode(Integer.parseInt(values[0]));

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        int idx = 1;

        while(!q.isEmpty()){
            TreeNode node = q.poll();

            // construct left child
            if(idx < values.length){

                if(!values[idx].equals("null")){
                    node.left = new TreeNode(Integer.parseInt(values[idx]));
                    q.offer(node.left);

                }

            }

            idx++;

            // construct right child
            if(idx < values.length){

                if(!values[idx].equals("null")){
                    node.right = new TreeNode(Integer.parseInt(values[idx]));
                    q.offer(node.right);

                }
            }
            
            idx++;
        }

        return root;
    }
}
