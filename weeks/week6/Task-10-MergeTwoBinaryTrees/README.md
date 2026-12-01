# Task 10 - Merge Two Binary Trees

LeetCode: https://leetcode.com/problems/merge-two-binary-trees/

## 1. Problem

Combine two binary trees position by position. Add the values where both trees have a node and keep the existing subtree where only one tree has a node.

## 2. Approach

1. If either node is missing, return the other subtree.
2. When both nodes exist, create a node with their sum.
3. Merge the two left children and the two right children into the new node's child slots.

### Example trace

1. For `[1,3,2,5]` and `[2,1,3,null,4,null,7]`, the new root is `1 + 2 = 3`.
2. The left pair gives `3 + 1 = 4`. Its left child `5` and right child `4` come from their original subtrees.
3. The right pair gives `2 + 3 = 5`. Its only child is the right leaf `7`. The result is `[3,4,5,5,4,null,7]`.

### Challenges and testing

Children must be paired on the same side. A subtree with no matching node can be reused as a whole. Local checks cover the trace, two empty trees, one empty tree, input preservation, and two overlapping chains of 2,000 nodes.

## 3. Time Complexity

**Time complexity** — O(k + 1), where `k` is the number of positions with nodes in both trees. Each such position spawns two calls, and a missing node stops that branch.

## 4. Space Complexity

**Space complexity** — O(d + 1) auxiliary space for recursion, where `d` is the deepest chain of overlapping nodes. The result allocates `k` new nodes and shares subtrees that occur in only one input.

## 5. Reflection / Improvement

The merge itself leaves both inputs intact. If the result must be editable independently, copy the reused subtrees as well. That requires visiting and allocating a node at each occupied result position.

## Source Code

[Solution.java](./Solution.java) uses the `TreeNode` class supplied by LeetCode.
