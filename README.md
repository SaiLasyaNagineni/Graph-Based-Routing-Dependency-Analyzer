# Graph-Based-Routing-Dependency-Analyzer
# Graph-Based Routing & Dependency Analyzer (Java)

Graph utilities for modeling routing and dependency execution using adjacency lists.

## Features
- BFS/DFS reachability and traversal
- Directed cycle detection (dependency validation)
- Topological sort (valid execution order)
- Unweighted shortest path (routing)

## Architecture
- model/: Graph + Edge (adjacency list)
- algorithms/: BFS, DFS, TopologicalSort, CycleDetector, ShortestPath
- analysis/: DependencyAnalyzer (real-world dependency execution ordering)

## Run
mvn test

## Complexity
- BFS/DFS: O(V + E)
- Topological sort: O(V + E)
- Cycle detection: O(V + E)
- Shortest path (unweighted): O(V + E)

## Future Enhancements
- Weighted routing via Dijkstra
- Graph serialization (JSON)
- Benchmark module for large graphs
