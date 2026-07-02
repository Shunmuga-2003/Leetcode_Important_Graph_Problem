package Graphs;

import java.util.ArrayList;

public class CycleUndirected {
    public static void main(String[] args) {
        int V=4;
        int[][] edges={
                {0,1},{1,2},{2,3}
        };
        boolean[] visited=new boolean[V];
        ArrayList<ArrayList<Integer>> adjlist=new ArrayList<>();
        for(int i=0;i<V;i++){
            adjlist.add(new ArrayList<>());
        }
        for(int[] it:edges){
            int from=it[0];
            int to=it[1];
            adjlist.get(from).add(to);
            adjlist.get(to).add(from);
        }
        boolean cycleis=false;
        for(int i=0;i<V;i++){
            if(!visited[i]){
                if(cycle(i,-1,adjlist,visited)) {
                    cycleis=true;
                }
            }
        }
        System.out.println(cycleis?"true":"false");
    }

    private static boolean cycle(int node, int parent, ArrayList<ArrayList<Integer>> adjlist, boolean[] visited) {
        visited[node]=true;
        for(Integer it:adjlist.get(node)){
            if(!visited[it]){
               if( cycle(it,node,adjlist,visited)) return true;
            }
            else if(parent!=it){
                return true;
            }
        }
        return false;
    }
}
