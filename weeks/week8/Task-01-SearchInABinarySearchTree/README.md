# Task 01 - Search in a Binary Search Tree

LeetCode: https://leetcode.com/problems/search-in-a-binary-search-tree/

## 1. Problem

Find a value in a binary search tree and return the node that roots its subtree. Return `null` if the value is absent.

## 2. Approach

1. Start at the root. Return the current node when its value matches.
2. Move left if the target is smaller, or right if it is larger.
3. Return `null` when the next subtree is missing.

### Example trace

1. In `[4,2,7,1,3]`, search for `2`. At `4`, move left because `2 < 4`.
2. The next node has value `2`. Return that node with children `1` and `3`.

### Challenges and testing

The returned reference must include the matching node's existing children. Local checks cover the trace, a match at the root, an absent value, and a match at the end of a 5,000-node chain.

## 3. Time Complexity

**Time complexity** — O(h), where `h` is the height. The search follows one root-to-node path and takes O(n) in the worst case on a chain.

## 4. Space Complexity

**Space complexity** — O(1) auxiliary space. The loop keeps a single current-node reference.

## 5. Reflection / Improvement

The BST ordering is enough to discard one side at each step. A recursive version would follow the same route and use O(h) stack space.

## Source Code

[Solution.java](./Solution.java) uses the `TreeNode` class supplied by LeetCode.
