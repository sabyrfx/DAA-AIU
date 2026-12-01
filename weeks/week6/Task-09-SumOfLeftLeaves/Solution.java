class Solution {
    public int sumOfLeftLeaves(TreeNode root) {
        return sumLeaves(root, false);
    }

    private int sumLeaves(TreeNode node, boolean isLeftChild) {
        if (node == null) {
            return 0;
        }
        if (node.left == null && node.right == null) {
            return isLeftChild ? node.val : 0;
        }

        return sumLeaves(node.left, true) + sumLeaves(node.right, false);
    }
}
