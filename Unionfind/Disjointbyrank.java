package Graphs.Unionfind;

public class Disjointbyrank {
    private int[] parent;
    private int[] rank;
    public Disjointbyrank(int n) {
        parent = new int[n+1];
        rank = new int[n+1];
        for (int i = 0; i <n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }
    public int getparent(int node) {
        if (node == parent[node]) {
            return parent[node];
        }
        return parent[node] = getparent(parent[node]);
    }

    public void unionbyrank(int u, int v) {
        int ulp_u = getparent(u);
        int ulp_v = getparent(v);
        if (rank[ulp_u] < rank[ulp_v]) {
            parent[ulp_u] = ulp_v;
        } else if (rank[ulp_u] > rank[ulp_v]) {
            parent[ulp_v] = ulp_u;
        } else {
            parent[ulp_v] = ulp_u;
            rank[ulp_u]++;
        }
    }

    public static void main(String[] args) {
        Disjointbyrank ds = new Disjointbyrank(7);
        ds.unionbyrank(1, 2);
        ds.unionbyrank(2, 4);
        ds.unionbyrank(3, 4);
        ds.unionbyrank(6, 7);
        ds.unionbyrank(5, 6);
        ds.unionbyrank(2, 7);
        ds.unionbyrank(2, 5);
        if (ds.getparent(1) == ds.getparent(5)) {
            System.out.println("same");
        } else {
            System.out.println("not same");
        }
    }
}
