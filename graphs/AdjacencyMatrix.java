package graphs;

public class AdjacencyMatrix {
    public static void main(String[] args) {

        int vertices = 4;
        int[][] graph = new int[vertices][vertices];

        // Add undirected edges
        graph[0][1] = 1;
        graph[1][0] = 1;

        graph[0][2] = 1;
        graph[2][0] = 1;

        graph[1][3] = 1;
        graph[3][1] = 1;

        graph[2][3] = 1;
        graph[3][2] = 1;
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                if (graph[i][j] == 1) {
                    System.out.println("Edge exists for " + i + " to " + j);
                } else {
                    System.out.println("Edge does'nt exists for " + i + " to " + j);

                }
            }
        }
        // To traverse the neighbors of vertex 0:
        for (int i = 0; i < vertices; i++) {
            if (graph[0][i] == 1) {
                System.out.println(i);
            }
        }
        // Edge does'nt exists for 0 to 0
        // Edge exists for 0 to 1
        // Edge exists for 0 to 2
        // Edge does'nt exists for 0 to 3
        // Edge exists for 1 to 0
        // Edge does'nt exists for 1 to 1
        // Edge does'nt exists for 1 to 2
        // Edge exists for 1 to 3
        // Edge exists for 2 to 0
        // Edge does'nt exists for 2 to 1
        // Edge does'nt exists for 2 to 2
        // Edge exists for 2 to 3
        // Edge does'nt exists for 3 to 0
        // Edge exists for 3 to 1
        // Edge exists for 3 to 2
        // Edge does'nt exists for 3 to 3
        // 1
        // 2
    }
}
