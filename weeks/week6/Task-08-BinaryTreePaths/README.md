# Task 08 - Binary Tree Paths

LeetCode: https://leetcode.com/problems/binary-tree-paths/

## 1. Problem

Return a string for every root-to-leaf path, joining node values with `->`.

## 2. Approach

1. Start at the root with an empty prefix.
2. Form the current path by appending the node value and a separator when needed.
3. Save the path at a leaf. At any other node, pass the current path to both child calls.

### Example trace

1. For `[1,2,3,null,5]`, start with `1` at the root.
2. Follow `2` to leaf `5` and save `1->2->5`.
3. Return to the root's prefix `1`, visit leaf `3`, and save `1->3`.

### Challenges and testing

Only leaves produce a result. Each branch gets its own string, so a sibling starts with the correct prefix. Local checks cover the trace, an empty tree, a single node, and a path with negative and multi-digit values.

## 3. Time Complexity

**Time complexity** — O(nh) in the worst case for `n` nodes and height `h` under the given value bounds. Each visit can copy a prefix of up to O(h) characters.

## 4. Space Complexity

**Space complexity** — O(h²) auxiliary space in the worst case, excluding the returned strings. Up to `h` active calls can hold prefixes of increasing lengths, and the stack itself uses O(h) space.

## 5. Reflection / Improvement

Immutable strings make backtracking automatic. A shared `StringBuilder` could restore its previous length after each child call, reducing auxiliary space to O(h) and time to O(n + L), where `L` is the total output length.

## Source Code

[Solution.java](./Solution.java) uses the `TreeNode` class supplied by LeetCode.
