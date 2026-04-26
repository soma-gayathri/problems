# Topic 01: Foundations

## Objective

Build beginner confidence and core habits:
- Understand what data structures and algorithms are.
- Learn Big-O intuition (not heavy math).
- Build the "read -> plan -> code -> dry run -> analyze" workflow.

## Teaching Flow For This Topic

Each session follows:
1. Concept brief (10 to 15 min).
2. Visual dry run (10 min).
3. Simple coding drills (20 to 40 min).
4. Reflection and recap (5 min).

## Concept Brief Script

Use simple language:
- Data structure = how data is organized.
- Algorithm = steps to solve a problem.
- Time complexity = how runtime grows with input size.
- Space complexity = extra memory used.

Big-O to teach first:
- `O(1)` constant.
- `O(log n)` halving search space.
- `O(n)` one pass.
- `O(n log n)` divide and combine.
- `O(n^2)` nested loops.

## Visual/Graphical Method

Use table-trace:

```text
Array: [3, 1, 4, 1, 5]
i   value   current_max
0   3       3
1   1       3
2   4       4
...
```

Use operation count comparisons:

```text
n = 1,000,000
O(n)      -> about 1,000,000 steps
O(log n)  -> about 20 steps
O(n^2)    -> about 10^12 steps
```

## Simple Practice Set (Before LeetCode)

1. Sum of array.
2. Maximum element in array.
3. Count vowels in a string.
4. Check if array is sorted.
5. Reverse a string.
6. Frequency count of characters.

## Beginner Mistakes To Catch

- Jumping into coding before understanding input/output.
- Ignoring edge cases like empty list.
- Using brute force but never discussing complexity.

## LeetCode After Session (Starter Set)

- Two Sum
- Contains Duplicate
- Valid Anagram
- Binary Search
- Find Pivot Index

## Mastery Checklist

- Can explain DS vs algorithm clearly.
- Can estimate rough complexity of basic loops.
- Can perform manual dry run without help.
- Can solve at least 3 Easy array/string problems end-to-end.

## Exit Criteria

Move to next topic when student can:
- Solve Easy problems with clear explanation.
- State time and space complexity after solving.
