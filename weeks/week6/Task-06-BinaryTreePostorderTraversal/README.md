# Task 06 - Binary Tree Postorder Traversal

LeetCode: https://leetcode.com/problems/binary-tree-postorder-traversal/

## 1. Problem

Return the values in a binary tree in left subtree, right subtree, node order.

## 2. Approach

1. Start with an empty list.
2. Stop at a missing node.
3. Visit the left subtree and then the right subtree. Add the current node once both calls return.

### Example trace

1. In `[1,2,3,null,4]`, visit the left subtree of `1` before adding `1`.
2. Node `2` has right child `4`. Add `4` and then `2`.
3. Visit the right subtree of `1` and add `3`. Add `1` last for `[4,2,3,1]`.

### Challenges and testing

A parent is added only after both subtrees have been processed. Local checks cover the trace, an empty tree, a single node, and a full tree.

## 3. Time Complexity

**Time complexity** — O(n). Each of the `n` nodes is visited and appended once.

## 4. Space Complexity

**Space complexity** — O(h) auxiliary space for the recursive stack, where `h` is the height. The returned list uses O(n) space.

## 5. Reflection / Improvement

The returns from the recursive calls give a clear point to process the parent. An iterative version could track visited nodes on an explicit stack with O(n) time and O(h) auxiliary space.

## Source Code

[Solution.java](./Solution.java) uses the `TreeNode` class supplied by LeetCode.
