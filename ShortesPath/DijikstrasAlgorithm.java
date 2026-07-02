package Graphs.ShortesPath;

import java.lang.reflect.Array;
import java.util.*;

class  pair{
    int dist;
    int node;
    public pair(int dist,int node){
        this.dist=dist;
        this.node=node;
    }
}
public class DijikstrasAlgorithm {
    public static void main(String[] args) {
        int v= 5;
        int[][] edges = {
                {0, 1, 4},
                {0, 2, 8},
                {1, 4, 6},
                {2, 3, 2},
                {3, 4, 10}
        };
        int src = 0;
        int[] distance=dijikstras(v,edges,src);
        List<Integer> list=new ArrayList<>();
        for(int it:distance){
            list.add(it);
        }
        System.out.println(list);
    }
    private static int[] dijikstras(int V, int[][] edges, int src) {
        ArrayList<ArrayList<pair>> adjlist=new ArrayList<>();
        for(int i=0;i<V;i++){
            adjlist.add(new ArrayList<>());
        }
        for(int i=0;i<V;i++) {
          int u=edges[i][0];
          int v=edges[i][1];
          int weight=edges[i][2];
          adjlist.get(u).add(new pair(weight,v));
          adjlist.get(v).add(new pair(weight,u));
        }
        PriorityQueue<pair> pq=new PriorityQueue<>((a,b)->a.dist-b.dist);
        pq.add(new pair(0,src));
        int[] distanceArray=new int[V];
        Arrays.fill(distanceArray,Integer.MAX_VALUE);
        distanceArray[src]=0;
        while (!pq.isEmpty()){
            pair temp=pq.poll();
            int node=temp.node;
            int nodeweight=temp.dist;
            for(pair it:adjlist.get(node)){
                int n=it.node;
                int w=it.dist;
                if(w+nodeweight<distanceArray[n]){
                    distanceArray[n]=w+nodeweight;
                    pq.add(new pair(distanceArray[n],n));
                }
            }
        }
        return distanceArray;
    }
}
