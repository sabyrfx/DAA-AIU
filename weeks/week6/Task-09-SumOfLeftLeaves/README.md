# Task 09 - Sum of Left Leaves

LeetCode: https://leetcode.com/problems/sum-of-left-leaves/

## 1. Problem

Add the values of all leaves that are the left child of their own parent.

## 2. Approach

1. Start at the root with its left-child flag set to `false`.
2. A missing node contributes `0`. A leaf contributes its value if its flag is `true`.
3. At any other node, add the results from its left child with flag `true` and right child with flag `false`.

### Example trace

1. For `[3,9,20,null,null,15,7]`, the left child `9` is a leaf and contributes `9`.
2. Node `20` is internal. Its left leaf `15` contributes `15` and its right leaf `7` contributes `0`.
3. Return `9 + 15 = 24`.

### Challenges and testing

The root has no parent. An internal node on the left also contributes nothing by itself. Local checks cover the trace, an empty tree, a root-only tree, and a negative left leaf.

## 3. Time Complexity

**Time complexity** — O(n). Each node is checked once.

## 4. Space Complexity

**Space complexity** — O(h) auxiliary space for recursion, where `h` is the tree height.

## 5. Reflection / Improvement

Passing the flag makes the leaf rule explicit. A parent could instead check its own left child directly and recurse without the flag. The complexity would stay O(n) time and O(h) auxiliary space.

## Source Code

[Solution.java](./Solution.java) uses the `TreeNode` class supplied by LeetCode.
