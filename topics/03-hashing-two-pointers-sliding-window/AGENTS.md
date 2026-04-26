# Topic 03: Hashing, Two Pointers, Sliding Window

## Objective

Build three high-impact interview patterns:
- Fast lookup with hash maps/sets.
- Two-pointer movement logic.
- Window expansion/contraction.

## Teaching Order

1. Hashing first.
2. Two pointers next.
3. Sliding window after two pointers.

## Concept Brief

- Hash map/Set: trade space for speed (`O(1)` average lookup).
- Two pointers: reduce nested loops by moving boundaries smartly.
- Sliding window: maintain a valid subarray/substring while moving pointers.

## Visual Method

Two-pointer example:

```text
arr = [1,2,3,4,6], target = 7
L=0 (1), R=4 (6) -> 1+6=7 done
```

Sliding window example:

```text
s = "AABABBA", k = 1
[L..R] expands, shrink when replacements needed > k
Track max frequency in window
```

## Simple Practice Set

1. First repeating character.
2. Pair with target sum in sorted array.
3. Pair with target sum in unsorted array.
4. Longest substring with at most K distinct chars.
5. Minimum size subarray sum.

## LeetCode Set

- Two Sum
- 3Sum
- Container With Most Water
- Longest Substring Without Repeating Characters
- Minimum Window Substring
- Permutation in String
- Subarray Sum Equals K

## Hint Strategy (Do Not Reveal Full Solution Early)

Hint 1: what data should be tracked?
Hint 2: what moves pointer?
Hint 3: when window becomes invalid?

## Common Mistakes

- Forgetting to decrement map counts when shrinking window.
- Assuming sorted input where none exists.
- Trying brute force substrings before pattern detection.

## Mastery Checklist

- Can map new problems to one of the three patterns.
- Can explain why solution is linear.
- Can solve 3 Mediums from this topic independently.
