# Greedy Algorithms Notes

Last updated: 2026-04-26

## Brief Summary

Greedy algorithms make the best local choice at each step and never revisit past decisions.

Use greedy when:
- There is a clear optimization goal (minimize/maximize).
- A local best choice can be proven to lead to a global optimum.
- The problem has greedy choice property and optimal substructure.

Important:
- The hardest part is proof, not implementation.
- Always test candidate rules with small counterexamples.

## Standard Greedy Template

1. Define objective clearly.
2. Guess a greedy rule (often after sorting).
3. Validate with small examples.
4. Prove correctness:
- Exchange argument, or
- Greedy stays ahead.
5. Implement and check edge cases.

## Visual 1: Interval Scheduling

Goal: choose max number of non-overlapping intervals.

```text
Intervals: (1,4), (3,5), (0,6), (5,7), (8,9)
Sort by end: (1,4), (3,5), (0,6), (5,7), (8,9)

Pick (1,4)   -> last_end = 4
Skip (3,5)   -> overlap
Skip (0,6)   -> overlap
Pick (5,7)   -> last_end = 7
Pick (8,9)   -> last_end = 9

Chosen: (1,4), (5,7), (8,9)
```

Why this works:
- Earliest finishing choice leaves maximum room for future intervals.

## Visual 2: Jump Game (Reachability)

Goal: determine if we can reach last index.

```text
nums = [2,3,1,1,4]

i   nums[i]   farthest = max(farthest, i + nums[i])
0      2      2
1      3      4
2      1      4
3      1      4

farthest >= last_index => reachable
```

## Common Greedy Pitfalls

- Wrong sort key (start vs end, low vs high).
- Assuming greedy works without proof.
- Ignoring equality boundaries (`start == last_end`).
- Using greedy where DP is required.

## Starter LeetCode Practice

- 455. Assign Cookies
- 55. Jump Game
- 45. Jump Game II
- 435. Non-overlapping Intervals
- 452. Minimum Number of Arrows to Burst Balloons
- 134. Gas Station
- 763. Partition Labels
- 122. Best Time to Buy and Sell Stock II

## Good Learning Resources

YouTube:
- Abdul Bari: https://www.youtube.com/@abdul_bari
- NeetCode: https://www.youtube.com/@NeetCode
- take U forward (Striver): https://www.youtube.com/@takeUforward
- freeCodeCamp.org: https://www.youtube.com/@freecodecamp

Blogs:
- GeeksforGeeks Intro: https://www.geeksforgeeks.org/dsa/introduction-to-greedy-algorithm-data-structures-and-algorithm-tutorials/
- GeeksforGeeks Structure: https://www.geeksforgeeks.org/dsa/greedy-algorithms-general-structure-and-applications/
- HackerEarth Basics: https://www.hackerearth.com/practice/algorithms/greedy/basics-of-greedy-algorithms/tutorial/
- freeCodeCamp Forum Guide: https://forum.freecodecamp.org/t/greedy-algorithms/297489

Visualization tool:
- VisuAlgo: https://visualgo.net/en
