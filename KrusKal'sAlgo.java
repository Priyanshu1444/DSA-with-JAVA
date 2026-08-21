import java.util.*;

public class OptimizedKruskal {

    // Compressed Edge representation to save memory allocation overhead
    static class Edge implements Comparable<Edge> {
        final int src, dest, wt;

        public Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }

        // Highly optimized sort comparison
        @Override
        public int compareTo(Edge other) {
            return Integer.compare(this.wt, other.wt);
        }
    }

    public static int kruskalMST(int V, List<Edge> edges) {
        // Step 1: Sort all edges. Collections.sort uses Timsort, which is highly efficient O(E log E)
        Collections.sort(edges);

        // Inline DSU arrays to save allocations and exploit CPU Cache Line locality
        int[] parent = new int[V];
        int[] rank = new int[V];
        for (int i = 0; i < V; i++) {
            parent[i] = i;
        }

        int totalMinCost = 0;
        int edgesCount = 0;

        // Step 2: Iterate through sorted edges
        for (int i = 0; i < edges.size(); i++) {
            Edge edge = edges.get(i);
            
            // Inline Find with Path Compression
            int rootSrc = edge.src;
            while (rootSrc != parent[rootSrc]) {
                parent[rootSrc] = parent[parent[rootSrc]]; // Path halving: ultra-fast compression variant
                rootSrc = parent[rootSrc];
            }

            int rootDest = edge.dest;
            while (rootDest != parent[rootDest]) {
                parent[rootDest] = parent[parent[rootDest]]; // Path halving
                rootDest = parent[rootDest];
            }

            // Inline Union by Rank 
            if (rootSrc != rootDest) {
                if (rank[rootSrc] < rank[rootDest]) {
                    parent[rootSrc] = rootDest;
                } else if (rank[rootSrc] > rank[rootDest]) {
                    parent[rootDest] = rootSrc;
                } else {
                    parent[rootDest] = rootSrc;
                    rank[rootSrc]++;
                }

                totalMinCost += edge.wt;
                edgesCount++;

                // OPTIMIZATION: Early termination. A valid MST can never have more than V - 1 edges.
                if (edgesCount == V - 1) {
                    return totalMinCost;
                }
            }
        }

        // Return -1 if the graph is disconnected and a spanning tree is impossible
        return (edgesCount == V - 1) ? totalMinCost : -1;
    }

    public static void main(String[] args) {
        int V = 4;
        List<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 1, 10));
        edges.add(new Edge(0, 2, 6));
        edges.add(new Edge(0, 3, 5));
        edges.add(new Edge(1, 3, 15));
        edges.add(new Edge(2, 3, 4));

        int mstCost = kruskalMST(V, edges);
        System.out.println("Minimum Total Cost of MST: " + mstCost); // Outputs: 19
    }
}
