package Graphs.Unionfind;

import java.util.*;

class Pair {
    int node;
    int distance;
    public Pair(int node, int distance) {
        this.node = node;
        this.distance = distance;
    }
}

public class ShortestPath {
    public List<Integer> shortestPath(int n, int m, int[][] edges) {
        // Step 1: Build adjacency list
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];
            adj.get(u).add(new Pair(v, w));
            adj.get(v).add(new Pair(u, w)); // undirected
        }

        // Step 2: Dijkstra's initialization
        int[] dist = new int[n + 1];
        int[] parent = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        for (int i = 1; i <= n; i++) {
            parent[i] = i;
        }

        dist[1] = 0;
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->a.distance-b.distance);
        pq.add(new Pair(1, 0));

        // Step 3: Dijkstra's algorithm
        while (!pq.isEmpty()) {
            Pair cur = pq.poll();
            int u = cur.node;
            int curDist = cur.distance;

            if (curDist > dist[u]) continue;

            for (Pair edge : adj.get(u)) {
                int v = edge.node;
                int weight = edge.distance;
                if (curDist + weight < dist[v]) {
                    dist[v] = curDist + weight;
                    pq.add(new Pair(v, dist[v]));
                    parent[v] = u;
                }
            }
        }

        // Step 4: Path reconstruction
        List<Integer> path = new ArrayList<>();
        if (dist[n] == Integer.MAX_VALUE) {
            path.add(-1);
            return path;
        }

        int curr = n;
        while (parent[curr] != curr) {
            path.add(curr);
            curr = parent[curr];
        }
        path.add(1);
        Collections.reverse(path);

        return path;
    }
}

 class Main {
    public static void main(String[] args) {
        int n = 5, m = 6;
        int[][] edges = {
                {1, 2, 2},
                {2, 5, 5},
                {2, 3, 4},
                {1, 4, 1},
                {4, 3, 3},
                {3, 5, 1}
        };

        ShortestPath sol = new ShortestPath();
        List<Integer> ans = sol.shortestPath(n, m, edges);
        int[] fin=ans.stream().mapToInt(Integer::intValue).toArray();
        for(int it:fin){
            System.out.println(it);
        }
        System.out.println(ans);
    }
}
