package Graphs.Unionfind;
public class DisjointSetbysize {
    int[] parent;
    int[] size;
    public DisjointSetbysize(int n) {
        this.parent = new int[n];
        this.size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }
    public  int findparent(int node) {
        if(parent[node]==node){
            return node;
        }
        return parent[node]=findparent(parent[node]);
    }
    public boolean unionBySize(int u, int v){
        int ulp_u=findparent(u);
        int ulp_v=findparent(v);
        if(ulp_u==ulp_v) return false;
        if(size[ulp_u]>size[ulp_v]){
            parent[ulp_v]=ulp_u;
            size[ulp_u]+=size[ulp_v];
        }
        else{
            parent[ulp_u]=ulp_v;
            size[ulp_v]+=size[ulp_u];
        }
        return false;
    }
    public static void main(String[] args) {
        DisjointSetbysize dsu = new DisjointSetbysize(7);
        dsu.unionBySize(1, 2);
        dsu.unionBySize(2, 3);
        dsu.unionBySize(4, 5);
        dsu.unionBySize(6, 5);
        dsu.unionBySize(3, 6);
        System.out.println(dsu.connected(2, 6)); // true
        System.out.println(dsu.connected(1, 4)); // true
        System.out.println(dsu.connected(1, 0)); // false
    }
    public boolean connected(int u, int v) {
        return findparent(u) == findparent(v);
    }
}
