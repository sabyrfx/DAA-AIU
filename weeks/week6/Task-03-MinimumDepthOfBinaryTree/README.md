# Task 03 - Minimum Depth of Binary Tree

LeetCode: https://leetcode.com/problems/minimum-depth-of-binary-tree/

## 1. Problem

Return the number of nodes on the shortest path from the root to a leaf. A leaf has no children, and an empty tree has depth `0`.

## 2. Approach

1. Enqueue the root at depth `1`.
2. Remove the nodes at the current depth and check whether each is a leaf. Return the current depth as soon as a leaf is found.
3. Queue the existing children and advance the depth after the current level is processed.

### Example trace

1. In `[1,2,3,4,null]`, visit `1` at depth `1` and enqueue `2` and `3`.
2. At depth `2`, visit `2`. It has child `4`, so enqueue `4` for the next level.
3. Visit `3`, which has no children, and return `2`.

### Challenges and testing

A missing child alone does not make a node a leaf. Local checks cover the trace, empty and single-node trees, and a chain of 100,000 nodes.

## 3. Time Complexity

**Time complexity** — O(n) in the worst case. The loop may visit every node before reaching a leaf.

## 4. Space Complexity

**Space complexity** — O(w) auxiliary space, where `w` is the widest level. The queue can contain parts of two adjacent levels.

## 5. Reflection / Improvement

Visiting the levels in order makes the first leaf enough. A depth-first solution can use O(h) auxiliary space for height `h`, but it needs more bookkeeping to find the shallowest leaf.

## Source Code

[Solution.java](./Solution.java) uses the `TreeNode` class supplied by LeetCode.
