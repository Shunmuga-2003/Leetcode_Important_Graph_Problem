package Graphs.Unionfind;

import java.util.Arrays;
class DisjointSetbySize {
    int[] parent, size;
    public DisjointSetbySize(int n) {
        parent = new int[n+1];
        size = new int[n+1];
        for (int i = 0; i <= n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }
    public int findparent(int node) {
        if (parent[node] == node) return node;
        return parent[node] = findparent(parent[node]);
    }
    public boolean unionBySize(int u, int v) {
        int ulp_u = findparent(u), ulp_v = findparent(v);
        if (ulp_u == ulp_v) return false; // cycle
        if (size[ulp_u] > size[ulp_v]) {
            parent[ulp_v] = ulp_u;
            size[ulp_u] += size[ulp_v];
        } else {
            parent[ulp_u] = ulp_v;
            size[ulp_v] += size[ulp_u];
        }
        return true;
    }
}

public class RedundantConnection2 {
    public static int[] findRedundantDirectedConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n + 1];
        Arrays.fill(parent, 0);

        int[] cand1 = null, cand2 = null;

        // Step 1: check if a node has two parents
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            if (parent[v] == 0) {
                parent[v] = u;
            } else {
                // node v has two parents
                cand1 = new int[]{parent[v], v}; // first edge
                cand2 = new int[]{u, v};        // second edge
                edge[1] = 0; // invalidate cand2 temporarily
            }
        }

        // Step 2: run union-find ignoring cand2
        DisjointSetbySize ds = new DisjointSetbySize(n);
        for (int[] edge : edges) {
            //if (edge[1] == 0) continue; // skip invalid edge
            int u = edge[0], v = edge[1];
            if (!ds.unionBySize(u, v)) {
                // cycle detected
                if (cand1 == null) {
                    return edge; // case 1: normal cycle
                } else {
                    return cand1; // case 2: node has two parents + cycle
                }
            }
        }

        // case 3: node had two parents but no cycle
        return cand2;
    }

    public static void main(String[] args) {
        int[][] edges = {
                {1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}
        };
        int[] ans = findRedundantDirectedConnection(edges);
        System.out.println(Arrays.toString(ans));
    }
}