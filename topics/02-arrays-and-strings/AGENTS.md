# Topic 02: Arrays and Strings

## Objective

Teach linear data manipulation and pattern recognition:
- Traversal patterns.
- Prefix/suffix ideas.
- In-place updates.
- String scanning and parsing basics.

## Session Sequence

1. Concept brief.
2. One visual example.
3. Two easy custom tasks.
4. One pattern task.
5. One LeetCode carryover task.

## Concept Brief

- Array gives index-based access.
- Strings are character arrays with extra care for immutability.
- Many interview problems are "single pass + condition + state update."

## Visual Method

Use index-state chart:

```text
s = "abca"
i   s[i]   seen
0   a      {a}
1   b      {a,b}
2   c      {a,b,c}
3   a      duplicate found
```

Use prefix sum sketch:

```text
arr:    [2, 1, 3, 4]
prefix: [2, 3, 6, 10]
sum(l..r) = prefix[r] - prefix[l-1]
```

## Simple Practice Set

1. Move all zeros to end.
2. Remove duplicates from sorted array.
3. Rotate array by k.
4. Find second largest element.
5. Reverse words in sentence.
6. Longest common prefix (small set).

## LeetCode Set (Easy -> Medium Intro)

- Best Time to Buy and Sell Stock
- Product of Array Except Self
- Longest Common Prefix
- Valid Palindrome
- Merge Strings Alternately
- Maximum Subarray

## Common Mistakes

- Off-by-one errors.
- Mutating data when problem expects preserved input.
- Mixing up character and substring operations.

## Mastery Checklist

- Can design one-pass scans with clear invariants.
- Can explain when to use extra array vs in-place.
- Can solve at least 4 Easy + 2 Medium from this topic.
