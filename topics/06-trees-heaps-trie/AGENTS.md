# Topic 06: Trees, Heaps, Trie

## Objective

Teach hierarchical structures and priority behavior:
- Tree traversal patterns.
- Heap for top-k and priority retrieval.
- Trie for prefix search.

## Concept Brief

- Tree traversal families:
  - DFS: preorder, inorder, postorder.
  - BFS: level order with queue.
- Heap gives fast min/max extraction.
- Trie stores characters by prefix path.

## Visual Method

Tree traversal map:

```text
      4
    /   \
   2     6
  / \   / \
 1  3  5  7
```

Explain:
- Preorder: root-left-right
- Inorder: left-root-right
- Postorder: left-right-root
- Level order: by depth levels

Heap array mapping:

```text
index i
left child  = 2*i + 1
right child = 2*i + 2
```

Trie word insert:

```text
cat, car share path c -> a
```

## Simple Practice Set

1. Tree max depth.
2. Invert binary tree.
3. Validate BST.
4. Kth largest using heap.
5. Trie insert/search/startsWith.

## LeetCode Set

- Maximum Depth of Binary Tree
- Binary Tree Level Order Traversal
- Validate Binary Search Tree
- Lowest Common Ancestor of a BST
- Kth Largest Element in an Array
- Top K Frequent Elements
- Implement Trie (Prefix Tree)

## Common Mistakes

- Confusing DFS order.
- Forgetting null checks in recursion.
- Using full sort where heap is better for top-k.

## Mastery Checklist

- Can choose DFS vs BFS intentionally.
- Can explain when heap beats sorting.
- Can implement basic trie operations.
