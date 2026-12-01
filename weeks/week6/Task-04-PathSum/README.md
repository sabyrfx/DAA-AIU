# Task 04 - Path Sum

LeetCode: https://leetcode.com/problems/path-sum/

## 1. Problem

Determine whether the tree has a path from its root to a leaf whose values add up to the target.

## 2. Approach

1. Put the root and its value on a stack.
2. Pop a node and its running sum. If it is a leaf and its sum matches, return `true`.
3. Push each existing child with the sum updated to include its value. Push right before left so left is processed first.
4. Return `false` if the stack empties without a match.

### Example trace

1. For `[5,4,8,11,null,null,4]` and target `20`, start with node `5` and sum `5`.
2. Add `(8,13)` and `(4,9)` to the stack. Pop `(4,9)` and push `(11,20)`.
3. Pop `(11,20)`. It is a leaf with the target sum, so return `true`.

### Challenges and testing

An internal node can reach the target even when no leaf does. Also, a negative value can reduce the running sum farther down a path. Local checks cover both cases, a match, an empty tree, and a chain of 5,000 nodes.

## 3. Time Complexity

**Time complexity** — O(n) in the worst case. A node is examined at most once.

## 4. Space Complexity

**Space complexity** — O(h) auxiliary space for the pending nodes and sums, where `h` is the height. At most one sibling per level waits while a branch is processed.

## 5. Reflection / Improvement

Storing the sum beside its node keeps sibling paths independent. The same idea works with recursion and a remaining target, with O(n) time and O(h) call-stack space.

## Source Code

[Solution.java](./Solution.java) uses the `TreeNode` class supplied by LeetCode.
