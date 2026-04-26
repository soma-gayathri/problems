# Topic 10: Greedy Algorithms

## Objective

Build strong intuition for greedy problem-solving:
- Identify when a greedy choice is valid.
- Choose the right ordering rule (sort key / priority rule).
- Explain why the local choice leads to a global optimum.

## Concept Brief

Greedy algorithm idea:
- Make the best local decision at each step.
- Do not revisit earlier decisions.
- Works only when the problem has the right structure.

Two core properties to check:
- Greedy Choice Property: a locally best choice can be part of a global optimum.
- Optimal Substructure: once we make a valid choice, the remaining problem is still optimal to solve.

Proof intuition we will practice:
- Exchange argument.
- Greedy stays ahead.
- Counterexample testing for wrong greedy rules.

## Standard Session Template (Greedy)

1. Brief concept explanation (10 to 15 min).
2. Two warm-up problems.
3. One guided problem with hint levels.
4. Visual dry run (table/ASCII).
5. Post-session LeetCode set.
6. Update tracker with: pattern, proof idea, common pitfall.

## Quick Recognition Checklist

A problem may be greedy if:
- Goal is minimize/maximize something.
- A sorted order or priority appears natural.
- A decision can be made now without needing full future simulation.
- Small counterexamples eliminate wrong choices and reveal one stable rule.

## Teaching Order

1. Sorting-based greedy (interval/activity style).
2. Array greedy (reachability and jumps).
3. Resource allocation (cookies, arrows, platforms style).
4. Greedy with proof writing practice.
5. Mixed set: choose greedy vs DP.

## Warm-Up Problems

1. Assign Cookies.
2. Activity Selection (maximum non-overlapping intervals).
3. Best Time to Buy and Sell Stock II.

## Guided Problem (with Hints)

Problem:
- `Non-overlapping Intervals` (remove minimum intervals to avoid overlap).

Hint 1:
- If we want to keep maximum intervals, what sort order helps us finish early?

Hint 2:
- Sort by end time, keep interval if `start >= last_end`, else count removal.

Hint 3:
- Keep the interval that ends earlier when overlap happens. This leaves more room for future intervals.

## Visual Explanation (ASCII)

### 1) Interval Greedy (Earliest Finish Time)

```text
Intervals: (1,4), (3,5), (0,6), (5,7), (8,9)
Sort by end: (1,4), (3,5), (0,6), (5,7), (8,9)

Pick (1,4)   -> last_end = 4
Skip (3,5)   -> overlap (3 < 4)
Skip (0,6)   -> overlap (0 < 4)
Pick (5,7)   -> last_end = 7
Pick (8,9)   -> last_end = 9

Chosen set: (1,4), (5,7), (8,9)
```

### 2) Jump Game Greedy (Farthest Reach)

```text
nums = [2,3,1,1,4]

i   nums[i]   farthest = max(farthest, i + nums[i])
0      2      2
1      3      4
2      1      4
3      1      4

Since farthest >= last_index (4), answer = reachable.
```

## Post-Session LeetCode Recommendations

- 455. Assign Cookies
- 55. Jump Game
- 45. Jump Game II
- 435. Non-overlapping Intervals
- 452. Minimum Number of Arrows to Burst Balloons
- 134. Gas Station
- 763. Partition Labels
- 122. Best Time to Buy and Sell Stock II

## Common Mistakes

- Picking a greedy rule without proving why it works.
- Sorting with wrong key (start vs end confusion).
- Missing equal-boundary cases (`start == last_end`).
- Forcing greedy on a DP problem.

## Mastery Checklist

- Can explain greedy choice in one sentence.
- Can provide either an exchange argument or stays-ahead intuition.
- Can produce one counterexample for an incorrect greedy rule.
- Can solve at least 4 Medium greedy problems confidently.

## Famous Learning Resources (YouTube + Blogs)

YouTube:
- Abdul Bari: https://www.youtube.com/@abdul_bari
- NeetCode: https://www.youtube.com/@NeetCode
- take U forward (Striver): https://www.youtube.com/@takeUforward
- freeCodeCamp.org: https://www.youtube.com/@freecodecamp

Blogs and written tutorials:
- GeeksforGeeks (Intro to Greedy): https://www.geeksforgeeks.org/dsa/introduction-to-greedy-algorithm-data-structures-and-algorithm-tutorials/
- GeeksforGeeks (General Structure): https://www.geeksforgeeks.org/dsa/greedy-algorithms-general-structure-and-applications/
- HackerEarth (Basics of Greedy): https://www.hackerearth.com/practice/algorithms/greedy/basics-of-greedy-algorithms/tutorial/
- freeCodeCamp Forum guide: https://forum.freecodecamp.org/t/greedy-algorithms/297489

Extra visual tool:
- VisuAlgo: https://visualgo.net/en
