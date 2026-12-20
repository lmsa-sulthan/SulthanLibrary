package SulthanLibrary.graph;

import SulthanLibrary.queue.SulthanQueue;

/**
 * A generic weighted, undirected simple graph built from linked adjacency lists.
 * Provides BFS, DFS, Dijkstra's shortest paths, Prim's MST, and Kruskal's MST
 * without relying on {@code java.util} collections.
 *
 * @param <T> the type of vertex labels stored in this graph
 */
public class SulthanGraph<T> {

    private static final class Vertex<T> {
        private final T label;
        private AdjEdge<T> edges;
        private Vertex<T> next;
        private boolean visited;
        private long distance;
        private Vertex<T> parent;

        private Vertex(T label) {
            this.label = label;
        }
    }

    private static final class AdjEdge<T> {
        private final Vertex<T> target;
        private final int weight;
        private AdjEdge<T> next;

        private AdjEdge(Vertex<T> target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }

    private static final class UndirectedEdge<T> {
        private final Vertex<T> from;
        private final Vertex<T> to;
        private final int weight;
        private UndirectedEdge<T> next;
        private boolean used;

        private UndirectedEdge(Vertex<T> from, Vertex<T> to, int weight, UndirectedEdge<T> next) {
            this.from = from;
            this.to = to;
            this.weight = weight;
            this.next = next;
        }
    }

    private Vertex<T> vertices;
    private UndirectedEdge<T> allEdges;
    private int vertexCount;
    private int edgeCount;

    /** Creates an empty graph. */
    public SulthanGraph() {
        this.vertices = null;
        this.allEdges = null;
        this.vertexCount = 0;
        this.edgeCount = 0;
    }

    /**
     * Adds a vertex if it does not already exist.
     *
     * @return {@code true} if the vertex was added, {@code false} if it already existed
     */
    public boolean addVertex(T label) {
        if (hasVertex(label)) {
            return false;
        }
        Vertex<T> node = new Vertex<>(label);
        if (vertices == null) {
            vertices = node;
        } else {
            Vertex<T> current = vertices;
            while (current.next != null) {
                current = current.next;
            }
            current.next = node;
        }
        vertexCount++;
        return true;
    }

    /** Returns {@code true} if a vertex with the given label exists. */
    public boolean hasVertex(T label) {
        return findVertex(label) != null;
    }

    /** Returns the number of vertices in the graph. */
    public int vertexCount() {
        return vertexCount;
    }

    /** Returns {@code true} if the graph contains no vertices. */
    public boolean isEmpty() {
        return vertexCount == 0;
    }

    /** Removes all vertices and edges from the graph. */
    public void clear() {
        vertices = null;
        allEdges = null;
        vertexCount = 0;
        edgeCount = 0;
    }

    /**
     * Adds an undirected weighted edge between two distinct vertices.
     * Missing vertices are created automatically. Self-loops and duplicate edges are rejected.
     *
     * @return {@code true} if the edge was added, {@code false} otherwise
     */
    public boolean addEdge(T fromLabel, T toLabel, int weight) {
        if (valuesEqual(fromLabel, toLabel) || hasEdge(fromLabel, toLabel)) {
            return false;
        }
        Vertex<T> from = getOrCreateVertex(fromLabel);
        Vertex<T> to = getOrCreateVertex(toLabel);
        appendAdjEdge(from, new AdjEdge<>(to, weight));
        appendAdjEdge(to, new AdjEdge<>(from, weight));
        allEdges = new UndirectedEdge<>(from, to, weight, allEdges);
        edgeCount++;
        return true;
    }

    /** Returns {@code true} if an edge exists between the two vertices. */
    public boolean hasEdge(T fromLabel, T toLabel) {
        Vertex<T> from = findVertex(fromLabel);
        if (from == null) {
            return false;
        }
        for (AdjEdge<T> edge = from.edges; edge != null; edge = edge.next) {
            if (valuesEqual(edge.target.label, toLabel)) {
                return true;
            }
        }
        return false;
    }

    /** Returns the number of undirected edges in the graph. */
    public int edgeCount() {
        return edgeCount;
    }

    /** Returns the formatted neighbor list of the specified vertex. */
    public String neighbors(T label) {
        Vertex<T> vertex = findVertex(label);
        return vertex == null ? "[]" : formatNeighbors(vertex);
    }

    /**
     * Runs Breadth-First Search starting from {@code start}.
     *
     * @return visit order formatted as {@code [A, B, C]}, or {@code []} if {@code start} is absent
     */
    public String bfs(T start) {
        Vertex<T> origin = findVertex(start);
        if (origin == null) {
            return "[]";
        }
        resetState();
        StringBuilder sb = new StringBuilder("[");
        SulthanQueue<Vertex<T>> queue = new SulthanQueue<>();
        origin.visited = true;
        queue.add(origin);

        while (!queue.isEmpty()) {
            Vertex<T> current = queue.remove();
            appendToken(sb, current.label);
            for (AdjEdge<T> edge = current.edges; edge != null; edge = edge.next) {
                if (!edge.target.visited) {
                    edge.target.visited = true;
                    queue.add(edge.target);
                }
            }
        }
        return sb.append(']').toString();
    }

    /**
     * Runs Depth-First Search starting from {@code start}.
     *
     * @return visit order formatted as {@code [A, B, C]}, or {@code []} if {@code start} is absent
     */
    public String dfs(T start) {
        Vertex<T> origin = findVertex(start);
        if (origin == null) {
            return "[]";
        }
        resetState();
        StringBuilder sb = new StringBuilder("[");
        visitDfs(origin, sb);
        return sb.append(']').toString();
    }

    /**
     * Computes shortest distances from {@code source} using Dijkstra's algorithm.
     * Requires non-negative edge weights. Unreachable vertices are reported as {@code INF}.
     */
    public String dijkstra(T source) {
        Vertex<T> origin = findVertex(source);
        if (origin == null) {
            return "{}";
        }
        runDijkstra(origin);
        StringBuilder sb = new StringBuilder("{");
        for (Vertex<T> current = vertices; current != null; current = current.next) {
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(current.label).append('=');
            sb.append(current.distance == Long.MAX_VALUE ? "INF" : current.distance);
        }
        return sb.append('}').toString();
    }

    /**
     * Finds the shortest path from {@code fromLabel} to {@code toLabel} using Dijkstra's algorithm.
     * Requires non-negative edge weights.
     *
     * @return formatted path with total cost, or {@code "no path"} if unreachable
     */
    public String shortestPath(T fromLabel, T toLabel) {
        Vertex<T> from = findVertex(fromLabel);
        Vertex<T> to = findVertex(toLabel);
        if (from == null || to == null) {
            return "no path";
        }
        runDijkstra(from);
        if (to.distance == Long.MAX_VALUE) {
            return "no path";
        }
        StringBuilder sb = new StringBuilder();
        appendPath(to, sb);
        return sb.append(" (cost ").append(to.distance).append(')').toString();
    }

    /**
     * Computes a Minimum Spanning Tree (for the connected component containing {@code start})
     * using Prim's algorithm.
     */
    public String prim(T start) {
        Vertex<T> origin = findVertex(start);
        if (origin == null) {
            return "[] total=0";
        }
        resetState();
        origin.distance = 0L;

        StringBuilder sb = new StringBuilder("[");
        long total = 0L;
        for (int i = 0; i < vertexCount; i++) {
            Vertex<T> current = closestUnvisited();
            if (current == null || current.distance == Long.MAX_VALUE) {
                break;
            }
            current.visited = true;
            if (current.parent != null) {
                if (sb.length() > 1) {
                    sb.append(", ");
                }
                sb.append(current.parent.label).append('-').append(current.label)
                  .append('(').append(current.distance).append(')');
                total += current.distance;
            }
            for (AdjEdge<T> edge = current.edges; edge != null; edge = edge.next) {
                if (!edge.target.visited && edge.weight < edge.target.distance) {
                    edge.target.distance = edge.weight;
                    edge.target.parent = current;
                }
            }
        }
        return sb.append("] total=").append(total).toString();
    }

    /**
     * Computes a Minimum Spanning Tree (or forest for disconnected graphs)
     * using Kruskal's algorithm with Union-Find path compression.
     */
    public String kruskal() {
        for (Vertex<T> current = vertices; current != null; current = current.next) {
            current.parent = current;
        }
        for (UndirectedEdge<T> edge = allEdges; edge != null; edge = edge.next) {
            edge.used = false;
        }

        StringBuilder sb = new StringBuilder("[");
        long total = 0L;
        for (int i = 0; i < edgeCount; i++) {
            UndirectedEdge<T> lightest = findLightestUnusedEdge();
            if (lightest == null) {
                break;
            }
            lightest.used = true;
            Vertex<T> rootFrom = findSetRoot(lightest.from);
            Vertex<T> rootTo = findSetRoot(lightest.to);
            if (rootFrom == rootTo) {
                continue;
            }
            rootFrom.parent = rootTo;
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(lightest.from.label).append('-').append(lightest.to.label)
              .append('(').append(lightest.weight).append(')');
            total += lightest.weight;
        }
        return sb.append("] total=").append(total).toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        for (Vertex<T> current = vertices; current != null; current = current.next) {
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(current.label).append('=').append(formatNeighbors(current));
        }
        return sb.append('}').toString();
    }

    private void visitDfs(Vertex<T> vertex, StringBuilder sb) {
        vertex.visited = true;
        appendToken(sb, vertex.label);
        for (AdjEdge<T> edge = vertex.edges; edge != null; edge = edge.next) {
            if (!edge.target.visited) {
                visitDfs(edge.target, sb);
            }
        }
    }

    private void runDijkstra(Vertex<T> origin) {
        resetState();
        origin.distance = 0L;

        for (int i = 0; i < vertexCount; i++) {
            Vertex<T> current = closestUnvisited();
            if (current == null || current.distance == Long.MAX_VALUE) {
                break;
            }
            current.visited = true;
            for (AdjEdge<T> edge = current.edges; edge != null; edge = edge.next) {
                if (!edge.target.visited && edge.weight >= 0) {
                    long candidate = current.distance + edge.weight;
                    if (candidate < edge.target.distance) {
                        edge.target.distance = candidate;
                        edge.target.parent = current;
                    }
                }
            }
        }
    }

    private void resetState() {
        for (Vertex<T> current = vertices; current != null; current = current.next) {
            current.visited = false;
            current.distance = Long.MAX_VALUE;
            current.parent = null;
        }
    }

    private Vertex<T> closestUnvisited() {
        Vertex<T> best = null;
        for (Vertex<T> current = vertices; current != null; current = current.next) {
            if (!current.visited && (best == null || current.distance < best.distance)) {
                best = current;
            }
        }
        return best;
    }

    private UndirectedEdge<T> findLightestUnusedEdge() {
        UndirectedEdge<T> best = null;
        for (UndirectedEdge<T> edge = allEdges; edge != null; edge = edge.next) {
            if (!edge.used && (best == null || edge.weight < best.weight)) {
                best = edge;
            }
        }
        return best;
    }

    private Vertex<T> findSetRoot(Vertex<T> vertex) {
        if (vertex.parent != vertex) {
            vertex.parent = findSetRoot(vertex.parent);
        }
        return vertex.parent;
    }

    private void appendPath(Vertex<T> vertex, StringBuilder sb) {
        if (vertex.parent != null) {
            appendPath(vertex.parent, sb);
            sb.append(" -> ");
        }
        sb.append(vertex.label);
    }

    private Vertex<T> getOrCreateVertex(T label) {
        Vertex<T> existing = findVertex(label);
        if (existing != null) {
            return existing;
        }
        addVertex(label);
        return findVertex(label);
    }

    private void appendAdjEdge(Vertex<T> vertex, AdjEdge<T> edge) {
        if (vertex.edges == null) {
            vertex.edges = edge;
            return;
        }
        AdjEdge<T> current = vertex.edges;
        while (current.next != null) {
            current = current.next;
        }
        current.next = edge;
    }

    private String formatNeighbors(Vertex<T> vertex) {
        StringBuilder sb = new StringBuilder("[");
        for (AdjEdge<T> edge = vertex.edges; edge != null; edge = edge.next) {
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(edge.target.label).append('(').append(edge.weight).append(')');
        }
        return sb.append(']').toString();
    }

    private Vertex<T> findVertex(T label) {
        for (Vertex<T> current = vertices; current != null; current = current.next) {
            if (valuesEqual(current.label, label)) {
                return current;
            }
        }
        return null;
    }

    private void appendToken(StringBuilder sb, T value) {
        if (sb.length() > 1) {
            sb.append(", ");
        }
        sb.append(value);
    }

    private boolean valuesEqual(T first, T second) {
        return first == null ? second == null : first.equals(second);
    }
}
