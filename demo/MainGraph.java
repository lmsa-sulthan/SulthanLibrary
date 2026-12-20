import SulthanLibrary.graph.SulthanGraph;

public class MainGraph {
    public static void main(String[] args) {
        SulthanGraph<String> graph = new SulthanGraph<>();

        graph.addEdge("A", "B", 2);
        graph.addEdge("A", "C", 5);
        graph.addEdge("B", "C", 1);
        graph.addEdge("B", "D", 4);
        graph.addEdge("C", "D", 2);

        System.out.println("Graph           : " + graph);
        System.out.println("Vertices/Edges  : " + graph.vertexCount() + " / " + graph.edgeCount());
        System.out.println("Self-loop added : " + graph.addEdge("A", "A", 1));
        System.out.println("Duplicate added : " + graph.addEdge("B", "A", 9));
        System.out.println("Neighbors of B  : " + graph.neighbors("B"));

        System.out.println("BFS from A      : " + graph.bfs("A"));
        System.out.println("DFS from A      : " + graph.dfs("A"));
        System.out.println("Dijkstra from A : " + graph.dijkstra("A"));
        System.out.println("Path A -> D     : " + graph.shortestPath("A", "D"));
        System.out.println("Prim MST (A)    : " + graph.prim("A"));
        System.out.println("Kruskal MST     : " + graph.kruskal());

        graph.addEdge("E", "F", 3);
        System.out.println("With island E-F : " + graph.dijkstra("A"));
        System.out.println("Path A -> F     : " + graph.shortestPath("A", "F"));
        System.out.println("Kruskal forest  : " + graph.kruskal());

        graph.clear();
        System.out.println("After clear     : empty=" + graph.isEmpty() + ", edges=" + graph.edgeCount());

        graph.addEdge("X", "Y", 7);
        System.out.println("Reused graph    : " + graph.shortestPath("X", "Y"));
    }
}
