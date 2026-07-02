package Graphs.Unionfind;

import java.util.ArrayList;
import java.util.PriorityQueue;

class pair1  {
    int distance;
    int node;

    public  pair1(int distance, int node) {
        this.distance = distance;
        this.node = node;
    }
}
public class MsTPrims {
    public static void main(String[] args) {
        MsTPrims prims = new MsTPrims();
        int V = 4;
        int[][] edges = {
                {0, 1, 1},
                {0, 2, 2},
                {1, 2, 2},
                {1, 3, 1},
                {2, 3, 2}
        };
        System.out.println(prims.spanningTree(V, edges)); // ✅ Output: 4
    }
    private static int spanningTree(int v, int[][] edges) {
        int n= edges.length;
        int m=edges[0].length;
        boolean[] visited=new boolean[v];
        ArrayList<ArrayList<pair1>> adjlist=new ArrayList<>();
        for(int i=0;i<v;i++){
            adjlist.add(new ArrayList<>());
        }
        for(int[] it:edges){
            adjlist.get(it[0]).add(new pair1(it[2],it[1]));
            adjlist.get(it[1]).add(new pair1(it[2],it[0]));
        }
        PriorityQueue<pair1> pq=new PriorityQueue<>((a,b)->a.distance-b.distance);
        pq.offer(new pair1(0,0));
        int sum=0;
        while (!pq.isEmpty()){
            pair1 temp=pq.poll();
            int weight=temp.distance;
            int node= temp.node;
            if(visited[node])continue;
            visited[node]=true;
            sum+=weight;
            for(pair1 curr:adjlist.get(node)){
                if (!visited[curr.node]){
                    pq.add(new pair1(curr.distance, curr.node));
                }
            }
        }
        return sum;
    }
}
