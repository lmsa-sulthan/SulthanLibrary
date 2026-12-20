# `SulthanLibrary.graph`

Generic weighted, undirected simple graph stored with linked vertices, linked adjacency lists, and a global edge list. Internally reuses `SulthanLibrary.queue.SulthanQueue` for BFS.

## Public API

| Method | Description | Time |
|--------|-------------|------|
| `SulthanGraph()` | Creates an empty graph | O(1) |
| `boolean addVertex(T label)` | Adds a vertex if absent | O(V) |
| `boolean hasVertex(T label)` | Checks whether a vertex exists | O(V) |
| `boolean addEdge(T from, T to, int weight)` | Adds an undirected edge (rejects self-loops and duplicates; auto-creates vertices) | O(V + deg) |
| `boolean hasEdge(T from, T to)` | Checks whether an edge exists | O(V + deg) |
| `int vertexCount()` | Returns vertex count | O(1) |
| `int edgeCount()` | Returns undirected edge count | O(1) |
| `boolean isEmpty()` | Returns `true` when `vertexCount == 0` | O(1) |
| `void clear()` | Removes all vertices and edges | O(1) |
| `String neighbors(T label)` | Formatted neighbor list `[B(2), ...]` | O(V + deg) |
| `String bfs(T start)` | Breadth-First Search visit order | O(V + E) |
| `String dfs(T start)` | Depth-First Search visit order | O(V + E) |
| `String dijkstra(T source)` | Shortest distances from `source` (`INF` if unreachable) | O(V^2) |
| `String shortestPath(T from, T to)` | Shortest path and cost, or `"no path"` | O(V^2) |
| `String prim(T start)` | Minimum Spanning Tree for the component containing `start` | O(V^2) |
| `String kruskal()` | Minimum Spanning Tree (or forest) using Union-Find | O(E^2) |
| `String toString()` | Formatted adjacency map | O(V + E) |

## Notes

- Dijkstra's algorithm assumes non-negative edge weights and uses `long` distances internally to prevent integer overflow when summing weights.
- Kruskal selects the lightest unused edge iteratively to avoid depending on `java.util` sorting.
