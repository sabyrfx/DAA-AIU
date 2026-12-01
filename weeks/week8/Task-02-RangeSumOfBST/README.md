# Task 02 - Range Sum of BST

LeetCode: https://leetcode.com/problems/range-sum-of-bst/

## 1. Problem

Add all node values in the BST that fall between `low` and `high`, including both endpoints.

## 2. Approach

1. Put the root on a stack and start the total at `0`.
2. Pop a node and add its value if it lies within the range.
3. Push each existing child. Repeat until the stack is empty and return the total.

### Example trace

1. In `[10,5,15,3,7,null,18]` with range `[7,15]`, visit `10` and start the total at `10`.
2. Visit `5`, `3`, and `7`. Only `7` qualifies, so the total is `17`.
3. Visit `15` and `18`. Add `15` and skip `18`, giving `32`.

### Challenges and testing

Both bounds are inclusive. Local checks cover the trace, equal bounds, a range with no matches, and a 20,000-node chain.

## 3. Time Complexity

**Time complexity** — O(n). This version visits all `n` nodes and checks the range once per node.

## 4. Space Complexity

**Space complexity** — O(h) auxiliary space, where `h` is the height. The depth-first stack holds at most one pending sibling per level plus the next node.

## 5. Reflection / Improvement

A full traversal keeps the range logic simple. A later version could use BST ordering to skip the left subtree when `node.val <= low` or the right subtree when `node.val >= high`. That can reduce visits while keeping the O(n) worst case.

## Source Code

[Solution.java](./Solution.java) uses the `TreeNode` class supplied by LeetCode.
