# Topic 04: Linked List, Stack, Queue

## Objective

Understand pointer-based structures and order constraints:
- Linked list node operations.
- LIFO (stack) and FIFO (queue).
- Classic pointer tricks.

## Concept Brief

- Linked list: dynamic node connections, no random indexing.
- Stack: last in, first out.
- Queue: first in, first out.
- Dummy nodes simplify linked list edge cases.

## Visual Method

Linked list pointer move:

```text
dummy -> 1 -> 2 -> 3 -> 4
prev      cur
```

Stack trace:

```text
push 3, push 5, pop -> 5, top -> 3
```

Queue trace:

```text
enqueue 1,2,3
dequeue -> 1
front -> 2
```

## Simple Practice Set

1. Reverse linked list.
2. Find middle node.
3. Detect cycle.
4. Valid parentheses using stack.
5. Implement queue using two stacks.

## LeetCode Set

- Reverse Linked List
- Linked List Cycle
- Merge Two Sorted Lists
- Remove Nth Node From End of List
- Valid Parentheses
- Min Stack
- Implement Queue using Stacks

## Teaching Notes

- Always draw nodes when teaching linked list.
- Ask student to explain what each pointer points to before coding.
- Test empty list, one node, and two nodes.

## Common Mistakes

- Losing `next` reference before re-linking.
- Not handling head deletion properly.
- Misunderstanding stack vs queue use case.

## Mastery Checklist

- Can perform pointer operations without confusion.
- Can explain stack/queue tradeoffs.
- Solves at least 5 core problems in this area.
