# Task 03 - Convert Sorted Array to Binary Search Tree

LeetCode: https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/

## 1. Problem

Turn a strictly increasing array into a binary search tree whose left and right subtree heights differ by at most one at every node.

## 2. Approach

1. Start with the index range covering the array.
2. Return `null` when the range is empty. Otherwise use the middle value as the root.
3. Recursively build the left side from the smaller indexes and the right side from the larger indexes. Picking the middle keeps their sizes within one element.

### Example trace

1. For `[-10,-3,0,5,9]`, the middle value `0` becomes the root.
2. The left range `[-10,-3]` has lower middle `-10`. The remaining value `-3` becomes its right child.
3. The right range `[5,9]` gives root `5` with right child `9`. Both branches have height `2`.

### Challenges and testing

Either middle works when a range has even length. Local checks compare the inorder traversal to the input and check balance at every node for single-element, even-length, odd-length, empty, and 10,000-element inputs.

## 3. Time Complexity

**Time complexity** — O(n). Each input value becomes a node once, and each call determines the midpoint in constant time.

## 4. Space Complexity

**Space complexity** — O(log n) auxiliary space for the recursive stack because each range is roughly half its parent's size. The result has O(n) nodes.

## 5. Reflection / Improvement

Index ranges keep the original array available and avoid creating smaller arrays. An iterative version would need to track the same ranges explicitly while keeping O(n) time.

## Source Code

[Solution.java](./Solution.java) uses the `TreeNode` class supplied by LeetCode.
