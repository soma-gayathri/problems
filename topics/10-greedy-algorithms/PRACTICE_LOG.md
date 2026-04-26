# Greedy Algorithms Practice Log

Last updated: 2026-04-26

## Session: 2026-04-26

### 1) Maximum Balanced String Partitions

- Problem summary:
Given a string of `L` and `R`, split into the maximum number of contiguous balanced substrings (`count(L) == count(R)`).
- Approach used:
Greedy running balance; increment partition count whenever balance returns to `0`.
- Key learning:
Cut at earliest valid balance point to maximize number of partitions.
- Status:
Practiced

### 2) Interval Scheduling (Maximum Non-overlapping Intervals)

- Problem summary:
From a set of intervals, choose the maximum number of non-overlapping intervals.
- Approach used:
Sort by end time, pick interval if `start >= last_end`.
- Key learning:
Earliest finishing interval leaves maximum space for future choices.
- Status:
Practiced
