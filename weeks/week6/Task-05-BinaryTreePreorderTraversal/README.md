# Task 05 - Binary Tree Preorder Traversal

LeetCode: https://leetcode.com/problems/binary-tree-preorder-traversal/

## 1. Problem

Return the values in a binary tree in node, left subtree, right subtree order.

## 2. Approach

1. Start with an empty list.
2. Stop at a missing node.
3. Add the current node, then visit its left and right subtrees in that order.

### Example trace

1. Start at `1` in `[1,2,3,null,4]` and add `1`.
2. Move left to `2` and add `2`. Its only child is `4`, so add `4` next.
3. Return to the right branch of `1` and add `3`. The result is `[1,2,4,3]`.

### Challenges and testing

The current node must be added before either child. Local checks cover the trace, an empty tree, a single node, and a full tree.

## 3. Time Complexity

**Time complexity** — O(n). Each node is visited and appended once.

## 4. Space Complexity

**Space complexity** — O(h) auxiliary space for the recursive stack, where `h` is the height. The returned list uses O(n) space.

## 5. Reflection / Improvement

Recording the node on arrival makes preorder easy to trace. With an explicit stack, pushing the right child first preserves left-first traversal with the same complexity.

## Source Code

[Solution.java](./Solution.java) uses the `TreeNode` class supplied by LeetCode.
