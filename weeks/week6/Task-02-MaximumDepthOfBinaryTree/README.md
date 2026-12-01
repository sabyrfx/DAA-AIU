# Task 02 - Maximum Depth of Binary Tree

LeetCode: https://leetcode.com/problems/maximum-depth-of-binary-tree/

## 1. Problem

Return the number of nodes on the longest path from the root to a leaf. An empty tree has depth `0`.

## 2. Approach

1. Put the root into a queue and start the depth at zero.
2. Save the queue size at the start of each level. Remove exactly that many nodes and add their existing children.
3. Increase the depth after the level finishes. Return it when the queue is empty.

### Example trace

1. In `[3,9,20,null,null,15,7]`, process `[3]`. Depth becomes `1` and the queue holds `[9,20]`.
2. Process `[9,20]`. Depth becomes `2` and the queue holds `[15,7]`.
3. Process `[15,7]`. The queue empties at depth `3`, which is the answer.

### Challenges and testing

Saving the queue size keeps newly added children in the next level. Local checks cover the trace, empty and single-node trees, and a chain of 10,000 nodes.

## 3. Time Complexity

**Time complexity** — O(n). Each node enters and leaves the queue once.

## 4. Space Complexity

**Space complexity** — O(w) auxiliary space, where `w` is the widest level. The queue can contain parts of two adjacent levels.

## 5. Reflection / Improvement

Counting levels makes depth easy to track and handles long chains without recursive calls. A depth-first stack with depth values would use O(h) auxiliary space for height `h`, which can save memory on wide trees.

## Source Code

[Solution.java](./Solution.java) uses the `TreeNode` class supplied by LeetCode.
