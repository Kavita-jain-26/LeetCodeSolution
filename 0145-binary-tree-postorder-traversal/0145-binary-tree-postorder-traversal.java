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
   /* public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        dfs(root, res);
        return res;
    }

    private void dfs(TreeNode root, List<Integer> res){
        if(root == null) return;

        dfs(root.left, res);
        dfs(root.right, res);
        res.add(root.val);
    }*/
    public List<Integer> postorderTraversal(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
    stack.push(root);

    while (!stack.isEmpty()) {
        TreeNode curr = stack.pop();
        res.add(curr.val);

        if (curr.left != null) {
            stack.push(curr.left);
        }

        if (curr.right != null) {
            stack.push(curr.right);
        }
    }

    Collections.reverse(res);

    return res;
    }
}  

 