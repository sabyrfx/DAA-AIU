# Task 01 - Binary Tree Inorder Traversal

LeetCode: https://leetcode.com/problems/binary-tree-inorder-traversal/

## 1. Problem

Return the values in a binary tree in left subtree, node, right subtree order.

## 2. Approach

1. Start with an empty list.
2. At a missing node, return to the caller.
3. Visit the left subtree, add the current value, then visit the right subtree.

### Example trace

1. Start at `1` in `[1,null,2,3]`. Its left subtree is empty, so add `1`.
2. Visit `2`. Before adding it, visit its left child `3` and add `3`.
3. Return to `2` and add it. The result is `[1,3,2]`.

### Challenges and testing

Inorder traversal delays recording a node until its left subtree is done. Local checks cover the trace, an empty tree, a single node, and a full tree.

## 3. Time Complexity

**Time complexity** — O(n). The traversal visits each of the `n` nodes once.

## 4. Space Complexity

**Space complexity** — O(h) auxiliary space for at most one active call per level, where `h` is the tree height. The returned list uses O(n) space.

## 5. Reflection / Improvement

The position of `values.add` determines the traversal order. An explicit stack can replace recursion while keeping O(n) time and O(h) auxiliary space.

## Source Code

[Solution.java](./Solution.java) uses the `TreeNode` class supplied by LeetCode.
