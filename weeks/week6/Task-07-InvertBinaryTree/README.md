# Task 07 - Invert Binary Tree

LeetCode: https://leetcode.com/problems/invert-binary-tree/

## 1. Problem

Mirror a binary tree by exchanging the left and right subtrees at every node. Return the root of the mirrored tree.

## 2. Approach

1. Return `null` for a missing subtree.
2. Invert the left and right subtrees and keep both returned roots.
3. Assign them to the opposite child slots and return the current root.

### Example trace

1. Start with `[4,2,7,1,3,6,9]`. Leaves return without changing shape.
2. At `2`, swap `1` and `3`. At `7`, swap `6` and `9`.
3. At `4`, put subtree `7` on the left and subtree `2` on the right. The result is `[4,7,2,9,6,3,1]`.

### Challenges and testing

Holding both subtree roots before assigning either child keeps both branches available. Local checks cover the trace, empty and single-node trees, and inverting an uneven tree twice.

## 3. Time Complexity

**Time complexity** — O(n). Each node is visited once and swaps two references.

## 4. Space Complexity

**Space complexity** — O(h) auxiliary space for recursion, where `h` is the height. The original nodes are reused.

## 5. Reflection / Improvement

Every node follows the same rule, so recursion mirrors the tree directly. An explicit depth-first stack can also swap the links in O(n) time and O(h) auxiliary space.

## Source Code

[Solution.java](./Solution.java) uses the `TreeNode` class supplied by LeetCode.
