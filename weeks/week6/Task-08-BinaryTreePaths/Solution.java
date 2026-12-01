import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> paths = new ArrayList<>();
        collectPaths(root, "", paths);
        return paths;
    }

    private void collectPaths(TreeNode node, String prefix, List<String> paths) {
        if (node == null) {
            return;
        }

        String path = prefix.isEmpty() ? Integer.toString(node.val) : prefix + "->" + node.val;
        if (node.left == null && node.right == null) {
            paths.add(path);
            return;
        }

        collectPaths(node.left, path, paths);
        collectPaths(node.right, path, paths);
    }
}
