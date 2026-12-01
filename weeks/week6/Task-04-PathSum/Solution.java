import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }

        Deque<Path> pending = new ArrayDeque<>();
        pending.push(new Path(root, root.val));

        while (!pending.isEmpty()) {
            Path path = pending.pop();
            TreeNode node = path.node;
            if (node.left == null && node.right == null && path.sum == targetSum) {
                return true;
            }
            if (node.right != null) {
                pending.push(new Path(node.right, path.sum + node.right.val));
            }
            if (node.left != null) {
                pending.push(new Path(node.left, path.sum + node.left.val));
            }
        }

        return false;
    }

    private static class Path {
        final TreeNode node;
        final int sum;

        Path(TreeNode node, int sum) {
            this.node = node;
            this.sum = sum;
        }
    }
}
