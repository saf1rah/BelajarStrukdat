import java.util.*;

public class DirectedGraph {
    static class Graph {
        int V;
        List<String> vertices;
        Map<String, List<String>> adj;

        Graph(int V) {
            this.V = V;
            vertices = new ArrayList<>();
            adj = new HashMap<>();
        }

        void addVertex(String name) {
            vertices.add(name);
            adj.put(name, new ArrayList<>());
        }

        void addEdge(String from, String to) {
            adj.get(from).add(to);
        }

        void BFS(String start) {
            Set<String> visited = new HashSet<>();
            Queue<String> queue = new LinkedList<>();

            visited.add(start);
            queue.add(start);

            System.out.print("Jalur BFS:\n" + start);

            while (!queue.isEmpty()) {
                String node = queue.poll();
                for (String neighbor : adj.get(node)) {
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        queue.add(neighbor);
                        System.out.print(" -> " + neighbor);
                    }
                }
            }
            System.out.println();
        }

        void DFS(String start) {
            Set<String> visited = new HashSet<>();
            System.out.print("Jalur DFS:\n" + start);
            dfsUtil(start, visited);
            System.out.println();
        }

        void dfsUtil(String node, Set<String> visited) {
            visited.add(node);
            for (String neighbor : adj.get(node)) {
                if (!visited.contains(neighbor)) {
                    System.out.print(" -> " + neighbor);
                    dfsUtil(neighbor, visited);
                }
            }
        }
    }

    public static void main(String[] args) {
        Graph g = new Graph(10);

        // Tambahkan 10 vertex
        g.addVertex("Gudang Malang");
        g.addVertex("Hub Malang");
        g.addVertex("Gudang Surabaya");
        g.addVertex("Hub Surabaya");
        g.addVertex("Gudang Batu");
        g.addVertex("Hub Batu");
        g.addVertex("Gudang Kediri");
        g.addVertex("Gudang Blitar");
        g.addVertex("Hub Jombang");
        g.addVertex("Hub Pasuruan");

        // Tambahkan 13 edges
        g.addEdge("Gudang Malang", "Hub Malang");
        g.addEdge("Hub Malang", "Gudang Surabaya");
        g.addEdge("Hub Malang", "Gudang Batu");
        g.addEdge("Gudang Batu", "Hub Batu");
        g.addEdge("Hub Batu", "Gudang Kediri");
        g.addEdge("Gudang Kediri", "Gudang Blitar");
        g.addEdge("Gudang Blitar", "Hub Jombang");
        g.addEdge("Hub Jombang", "Hub Surabaya");
        g.addEdge("Hub Surabaya", "Gudang Surabaya");
        g.addEdge("Gudang Malang", "Gudang Kediri");
        g.addEdge("Gudang Kediri", "Hub Pasuruan");
        g.addEdge("Hub Pasuruan", "Gudang Surabaya");
        g.addEdge("Hub Malang", "Hub Surabaya");

        // Output hasil BFS dan DFS dari Gudang Malang
        System.out.println("--- Rute Pengiriman ---");
        g.BFS("Gudang Malang");
        g.DFS("Gudang Malang");
    }
}
