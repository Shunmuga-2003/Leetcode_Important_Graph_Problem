package Graphs;

import java.util.ArrayList;
public class CycleinDirected {
    public static void main(String[] args) {
        int V = 4;
        int[][] edges = {
                {0, 1}, {0, 2}, {1, 2}, {2, 0}, {2, 3}
        };
        ArrayList<ArrayList<Integer>> adjlist = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adjlist.add(new ArrayList<>());
        }
        for (int[] it : edges) {
            adjlist.get(it[0]).add(it[1]);
        }
        boolean[] visited = new boolean[V];
        boolean[] pathvisited = new boolean[V];
        boolean cyclefound=false;
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (depthfirst(i, visited, pathvisited, adjlist)) {
                    cyclefound = true;
                    break;
                }
            }
        }
        System.out.println(cyclefound?true:false);
    }
    private static boolean depthfirst(int node, boolean[] visited, boolean[] pathvisited, ArrayList<ArrayList<Integer>> adjlist) {
        visited[node]=true;
        pathvisited[node]=true;

        for(Integer adj:adjlist.get(node)){
            if(!visited[adj]){
                if(depthfirst(adj,visited,pathvisited,adjlist)) return true;
            }
            else if(pathvisited[adj]==true){
                return true;
            }
        }
        pathvisited[node]=false;
        return false;
    }
}
