import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        traverse(root, values);
        return values;
    }

    private void traverse(TreeNode node, List<Integer> values) {
        if (node == null) {
            return;
        }

        traverse(node.left, values);
        traverse(node.right, values);
        values.add(node.val);
    }
}
