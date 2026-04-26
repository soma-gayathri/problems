# Topic 08: Dynamic Programming and Greedy

## Objective

Teach optimization techniques:
- DP for overlapping subproblems.
- Greedy when local choice leads to global optimum.

Note:
- For a dedicated, deeper Greedy module with standard session template and curated resources, continue in `topics/10-greedy-algorithms/AGENTS.md`.

## Concept Brief

Dynamic Programming:
- Define state.
- Define transition.
- Choose base cases.
- Compute in valid order.

Greedy:
- Make best local choice.
- Prove why this leads to global best.

## Teaching Order

1. 1D DP.
2. 2D DP.
3. Sequence DP (LIS/LCS style intuition).
4. Greedy basics and proof sketch.

## Visual Method

DP table fill:

```text
dp[i] = best answer up to i
or
dp[r][c] = answer for subgrid/range
```

Decision tree to DP:

```text
Try all choices -> repeated states -> memoization -> tabulation
```

Greedy counterexample check:

```text
If greedy fails on a small crafted case, do not force greedy.
```

## Simple Practice Set

1. Climbing stairs.
2. House robber.
3. Coin change (minimum coins).
4. Longest increasing subsequence (intro).
5. Jump game (greedy).
6. Merge intervals (greedy ordering).

## LeetCode Set

- Climbing Stairs
- House Robber
- Coin Change
- Longest Increasing Subsequence
- Partition Equal Subset Sum
- Jump Game
- Jump Game II
- Merge Intervals

## Common Mistakes

- Writing recursion without caching.
- Choosing wrong DP state.
- Using greedy without proof intuition.

## Mastery Checklist

- Can explain DP state and transition clearly.
- Can switch from recursion + memo to tabulation.
- Can justify a greedy approach or reject it with counterexample.
