# Topic 07: Graphs

## Objective

Build strong graph fundamentals:
- Representation (adj list/matrix).
- Traversal (BFS/DFS).
- Core interview graph patterns.

## Concept Brief

- Graph = nodes + edges.
- Directed vs undirected.
- Weighted vs unweighted.
- Connected components intuition.

## Teaching Order

1. Graph representation.
2. BFS/DFS traversal.
3. Connected components and cycle detection.
4. Topological sort.
5. Shortest path (BFS for unweighted, Dijkstra intro for weighted non-negative).

## Visual Method

Use small node map and color states:

```text
A - B - C
|   |
D - E
```

BFS levels:

```text
level 0: A
level 1: B, D
level 2: C, E
```

DFS color states:

```text
0 = unvisited, 1 = visiting, 2 = visited
```

## Simple Practice Set

1. Count connected components.
2. Flood fill.
3. Number of islands.
4. Detect cycle in undirected graph.
5. Course schedule (topological sort intro).

## LeetCode Set

- Number of Islands
- Clone Graph
- Course Schedule
- Pacific Atlantic Water Flow
- Rotting Oranges
- Network Delay Time
- Cheapest Flights Within K Stops

## Common Mistakes

- Forgetting visited checks causing infinite traversal.
- Wrong queue/stack usage for BFS/DFS.
- Overcomplicating with weighted shortest path when BFS is enough.

## Mastery Checklist

- Can convert problem statement into graph model.
- Can select BFS or DFS with reason.
- Can solve at least 3 Medium graph problems.
