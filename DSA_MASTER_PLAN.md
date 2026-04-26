# DSA Master Plan (Beginner to Interview Ready)

Last updated: 2026-04-26
Default language track: Python (can be adapted to C++/Java later)

## 1) Outcome We Are Targeting

By the end of this plan, you should be able to:
- Understand core data structures and algorithms, not just memorize code.
- Solve Easy and Medium problems confidently.
- Explain your approach clearly in interviews.
- Transition from guided learning to independent LeetCode solving.

## 2) Core Learning Rule For Every Session

Every session follows this exact order:
1. Concept brief (10 to 20 min): simple definition + one use case.
2. Visual explanation (10 to 20 min): diagram, dry run table, or ASCII flow.
3. Simple practice (20 to 40 min): tiny custom problems first.
4. Pattern practice (20 to 40 min): a slightly harder problem from same topic.
5. Reflection (5 to 10 min): what clicked, what was confusing, what to revise.
6. Post-session LeetCode (optional same day, required weekly): apply same pattern.

Important:
- We never jump to LeetCode first for new topics.
- We will revisit solved problems visually before and after practice when needed.

## 3) Weekly Rhythm (Recommended)

Use this pace if you can study 8 to 12 hours/week:
- Day 1: Learn concept + 2 simple problems.
- Day 2: 3 simple-to-medium pattern problems.
- Day 3: 2 problems + review notes.
- Day 4: LeetCode set (2 to 4 problems).
- Day 5: Mixed review + one timed problem.
- Day 6: Rest or light revision.
- Day 7: Weekly checkpoint.

If you are busy, do 4 days/week and keep the same order.

## 4) 24-Week Roadmap

### Week-by-Week Snapshot

| Week | Focus | Output Target |
|---|---|---|
| 0 | Setup + foundations | 6 to 10 tiny drills |
| 1 | Arrays basics | 8 to 12 problems |
| 2 | Strings + prefix ideas | 8 to 12 problems |
| 3 | Hashing patterns | 8 to 12 problems |
| 4 | Two pointers + sliding window | 8 to 12 problems |
| 5 | Linked list basics | 6 to 10 problems |
| 6 | Stack + queue | 6 to 10 problems |
| 7 | Recursion fundamentals | 6 to 10 problems |
| 8 | Binary search + sorting | 8 to 12 problems |
| 9 | Binary tree DFS | 6 to 10 problems |
| 10 | Tree BFS + BST | 6 to 10 problems |
| 11 | Heap / priority queue | 6 to 10 problems |
| 12 | Trie + mixed review | 5 to 8 problems |
| 13 | Graph representation + traversal | 6 to 10 problems |
| 14 | Graph BFS/DFS problems | 6 to 10 problems |
| 15 | Topological + shortest path intro | 6 to 10 problems |
| 16 | DP 1D | 6 to 10 problems |
| 17 | DP 2D and sequence DP | 6 to 10 problems |
| 18 | Greedy + interval patterns | 6 to 10 problems |
| 19 | LeetCode 75 sprint 1 | 12 to 18 problems |
| 20 | LeetCode 75 sprint 2 | 12 to 18 problems |
| 21 | Mixed timed sets | 10 to 14 problems |
| 22 | Top Interview 150 start | 10 to 14 problems |
| 23 | Weak-topic repair week | 8 to 12 problems |
| 24 | Mock interviews + revision | 8 to 12 problems |

### Phase 0 (Week 0): Setup + Problem Solving Basics
- Install editor, language runtime, and template.
- Learn input/output, loops, functions, arrays, strings.
- Learn Big-O basics and dry-run habit.
- Topic folder: `topics/01-foundations`

### Phase 1 (Weeks 1 to 4): Linear Data and Core Patterns
- Arrays and strings.
- Hash maps and sets.
- Two pointers and sliding window.
- Topic folders:
  - `topics/02-arrays-and-strings`
  - `topics/03-hashing-two-pointers-sliding-window`

Checkpoint target:
- 20 to 35 problems solved (mostly Easy, some Medium).

### Phase 2 (Weeks 5 to 8): Linked Structures + Search/Sort + Recursion
- Linked list, stack, queue.
- Recursion and backtracking basics.
- Binary search and core sorting intuition.
- Topic folders:
  - `topics/04-linked-list-stack-queue`
  - `topics/05-recursion-binary-search-sorting`

Checkpoint target:
- 45 to 60 cumulative problems.

### Phase 3 (Weeks 9 to 13): Trees + Heaps + Trie
- Tree traversal (DFS/BFS), BST basics.
- Heap as priority queue.
- Trie for prefix problems.
- Topic folder: `topics/06-trees-heaps-trie`

Checkpoint target:
- 70 to 90 cumulative problems.

### Phase 4 (Weeks 14 to 18): Graphs + Dynamic Programming + Greedy
- Graph representation and traversals.
- Shortest path basics.
- DP 1D/2D intuition and state transitions.
- Greedy proof intuition.
- Topic folders:
  - `topics/07-graphs`
  - `topics/08-dynamic-programming-greedy`
  - `topics/10-greedy-algorithms` (dedicated greedy deep dive)

Checkpoint target:
- 100 to 130 cumulative problems.

### Phase 5 (Weeks 19 to 24): Interview Practice and LeetCode Focus
- Timed sets.
- Mixed topic revision loops.
- Mock interview style explanation practice.
- Topic folder: `topics/09-leetcode-interview-prep`

Checkpoint target:
- Finish LeetCode 75 and begin/continue Top Interview 150.

## 5) Difficulty Progression Rules

- New topic:
  - 60% very simple custom problems.
  - 30% Easy platform problems.
  - 10% Medium intro problems.
- Comfortable topic:
  - 20% Easy.
  - 60% Medium.
  - 20% hard-medium/hard exploration.

## 6) Problem Solving Framework (Use Every Time)

1. Understand the problem.
- Inputs, outputs, constraints.
- Build one tiny example manually.

2. Brute force idea.
- Write the simplest correct approach first.

3. Optimize.
- Identify repeated work.
- Pick a data structure/pattern.

4. Dry run.
- Trace with a small test case.

5. Complexity.
- State time and space clearly.

6. Edge cases.
- Empty input, size 1, duplicates, negatives, limits.

## 7) Visual Explanation Protocol (Before/After Practice)

When you ask for visual explanation, we use one of these:
- Pointer movement chart.
- Recursion tree.
- BFS/DFS level table.
- DP table fill order.
- State transition diagram.

ASCII template we will use:

```text
Input: [ ... ]
Step 0: initialize pointers/state
Step 1: ...
Step 2: ...
Result: ...
```

## 8) Review System (Spaced Repetition)

For each solved problem:
- Review on Day 1, Day 3, Day 7, Day 14, Day 30.
- In each review: solve without looking for 10 to 20 minutes.
- If stuck, read only your hints first, not full solution.

Tag each problem:
- `new`, `review`, `mastered`, `revisit`.

## 9) Milestones

### Milestone A (around Week 4)
- Comfortable with arrays, strings, hash map, two pointers.
- Can solve Easy quickly and explain why the approach works.

### Milestone B (around Week 8)
- Comfortable with linked list, stack/queue, binary search basics.

### Milestone C (around Week 13)
- Comfortable with trees and heap patterns.

### Milestone D (around Week 18)
- Can solve core graph and DP interview patterns.

### Milestone E (around Week 24)
- Interview-style readiness with mixed timed sets.

## 10) Plan Files You Can Follow

- `topics/01-foundations/AGENTS.md`
- `topics/02-arrays-and-strings/AGENTS.md`
- `topics/03-hashing-two-pointers-sliding-window/AGENTS.md`
- `topics/04-linked-list-stack-queue/AGENTS.md`
- `topics/05-recursion-binary-search-sorting/AGENTS.md`
- `topics/06-trees-heaps-trie/AGENTS.md`
- `topics/07-graphs/AGENTS.md`
- `topics/08-dynamic-programming-greedy/AGENTS.md`
- `topics/09-leetcode-interview-prep/AGENTS.md`
- `topics/10-greedy-algorithms/AGENTS.md`
- `PROGRESS_TRACKER_TEMPLATE.md`

## 11) How We Will Run Live Sessions

In each session with you:
1. I explain the topic briefly.
2. I give one tiny example.
3. You try a simple problem.
4. I give hints, not immediate full answer.
5. We do visual dry run.
6. We add 2 to 4 post-session LeetCode problems.

This is now your default teaching flow.
