# Topic 05: Recursion, Binary Search, Sorting

## Objective

Strengthen algorithmic thinking:
- Recursive problem breakdown.
- Binary search as "answer space narrowing."
- Sorting behavior and when to use each strategy.

## Teaching Order

1. Recursion basics.
2. Binary search on sorted arrays.
3. Binary search on answer.
4. Sorting comparison and use cases.

## Concept Brief

- Recursion = base case + smaller subproblem.
- Binary search works when a monotonic condition exists.
- Merge sort and quick sort intuition matters more than memorized code.

## Visual Method

Recursion tree:

```text
f(4)
|- f(3)
   |- f(2)
      |- f(1) base
```

Binary search range:

```text
lo=0, hi=7, mid=3
condition(mid) ? move left/right
```

## Simple Practice Set

1. Factorial and Fibonacci (small n).
2. Power function fast exponentiation intuition.
3. First and last occurrence in sorted array.
4. Sqrt(x) integer floor by binary search.
5. Sort colors (counting vs pointers discussion).

## LeetCode Set

- Binary Search
- Search Insert Position
- Find First and Last Position of Element
- Koko Eating Bananas (binary search on answer)
- Sort Colors
- Merge Intervals

## Common Mistakes

- Missing/incorrect recursion base case.
- Infinite loop in binary search due to boundary update bug.
- Using sort blindly when linear-time logic is available.

## Mastery Checklist

- Can identify monotonic condition for binary search.
- Can dry-run recursion with call stack.
- Can explain complexity for merge sort and quick sort.
