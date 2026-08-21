import java.util.*;

public class PrimsAlgo {
    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    // Creates an undirected, weighted graph with 4 vertices
    public static void createGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        // Edge 0-1 (wt 10)
        graph[0].add(new Edge(0, 1, 10));
        graph[1].add(new Edge(1, 0, 10));

        // Edge 0-2 (wt 15)
        graph[0].add(new Edge(0, 2, 15));
        graph[2].add(new Edge(2, 0, 15));

        // Edge 0-3 (wt 30)
        graph[0].add(new Edge(0, 3, 30));
        graph[3].add(new Edge(3, 0, 30));

        // Edge 1-3 (wt 40)
        graph[1].add(new Edge(1, 3, 40));
        graph[3].add(new Edge(3, 1, 40));

        // Edge 2-3 (wt 50)
        graph[2].add(new Edge(2, 3, 50));
        graph[3].add(new Edge(3, 2, 50));
    }

    static class Pair implements Comparable<Pair> {
        int v;
        int cost;

        public Pair(int v, int cost) {
            this.v = v;
            this.cost = cost;
        }

        @Override
        public int compareTo(Pair p2) {
            return Integer.compare(this.cost, p2.cost); // Min-priority based on edge weight
        }
    }

    public static void prims(ArrayList<Edge> graph[], int V) {
        boolean vis[] = new boolean[V];
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        
        // Start from vertex 0 with a weight of 0
        pq.add(new Pair(0, 0));
        int finalCost = 0; // Total weight of the Minimum Spanning Tree

        while (!pq.isEmpty()) {
            Pair curr = pq.remove();

            // If the vertex is already part of the MST, skip it
            if (!vis[curr.v]) {
                vis[curr.v] = true;
                finalCost += curr.cost; // Add edge cost to final MST weight

                // Traverse all neighbors of the current vertex
                for (int i = 0; i < graph[curr.v].size(); i++) {
                    Edge e = graph[curr.v].get(i);
                    
                    // If the neighbor is not yet in the MST, add it to the priority queue
                    if (!vis[e.dest]) {
                        pq.add(new Pair(e.dest, e.wt));
                    }
                }
            }
        }

        System.out.println("Total Cost of Minimum Spanning Tree (MST): " + finalCost);
    }

    public static void main(String[] args) {
        int V = 4;
        @SuppressWarnings("unchecked")
        ArrayList<Edge> graph[] = new ArrayList[V];
        
        createGraph(graph);
        prims(graph, V);
    }
}

