import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int rangeSumBST(TreeNode root, int low, int high) {
        if (root == null) {
            return 0;
        }

        Deque<TreeNode> pending = new ArrayDeque<>();
        pending.push(root);
        int sum = 0;

        while (!pending.isEmpty()) {
            TreeNode node = pending.pop();
            if (low <= node.val && node.val <= high) {
                sum += node.val;
            }
            if (node.right != null) {
                pending.push(node.right);
            }
            if (node.left != null) {
                pending.push(node.left);
            }
        }

        return sum;
    }
}
