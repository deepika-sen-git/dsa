import java.util.*;

public class AdjacencyList {
    public static void main(String[] args) {
        int vertices = 4;

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        // Create empty adjacency lists:
        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        // Add undirected edges
        graph.get(0).add(1);
        graph.get(1).add(0);

        graph.get(0).add(2);
        graph.get(2).add(0);

        graph.get(1).add(3);
        graph.get(3).add(1);

        graph.get(2).add(3);
        graph.get(3).add(2);

        // Print graph
        for (int i = 0; i < vertices; i++) {
            System.out.println(i + " -> " + graph.get(i));
            // 0 -> [1, 2]
            // 1 -> [0, 3]
            // 2 -> [0, 3]
            // 3 -> [1, 2]
        }
    }
}
