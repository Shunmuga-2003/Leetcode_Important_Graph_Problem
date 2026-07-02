package Graphs;

import java.util.*;

public class CriticalConnections {
    public static int timer=1;
    public static void main(String[] args) {
        int n=4;
        int[][] connections={
                {0,1},{1,2},{2,0},{1,3}
        };
        System.out.println(criticalconnection(n,connections));
    }
    public static List<List<Integer>> criticalconnection(int n,int[][] connections){
        ArrayList<ArrayList<Integer>> adjlist=new ArrayList<>();
        for(int i=0;i<n;i++){
            adjlist.add(new ArrayList<>());
        }
        for(int[] it:connections){
            adjlist.get(it[0]).add(it[1]);
            adjlist.get(it[1]).add(it[0]);
        }
        List<List<Integer>> ans=new ArrayList<>();
        boolean[] visited=new boolean[n];
        int[] time=new int[n];
        int[] low=new int[n];
        dfs(0,-1, visited,time,low,adjlist,ans);
        return ans;
    }

    private static void dfs(int node, int parent, boolean[] visited, int[] time, int[] low, ArrayList<ArrayList<Integer>> adjlist, List<List<Integer>> ans) {
        visited[node]=true;
        time[node]=low[node]=timer;
        timer++;
        for (Integer adj:adjlist.get(node)){
            if(adj==parent) continue;
            if(!visited[adj]){
                dfs(adj,node,visited,time,low,adjlist,ans);
                low[node]=Math.min(low[node], low[adj]);
                if(low[adj]>time[node]){
                    ans.add(Arrays.asList(adj,node));
                }
            }
            else {
                low[node]=Math.min(low[node], low[adj]);
            }
        }
    }
}
