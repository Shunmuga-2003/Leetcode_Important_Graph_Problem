package Graphs.TopoSort;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Toposortbasic {
    public static void main(String[] args) {
        int n=4;
        int[][] edgelist= {{3, 0}, {1, 0}, {2, 0}};
        ArrayList<ArrayList<Integer>> adjlist=new ArrayList<>();
        for(int i=0;i<n;i++){
            adjlist.add(new ArrayList<>());
        }
        for(int[] ed:edgelist){
            int from=ed[0];
            int to=ed[1];
            adjlist.get(from).add(to);
        }
    }
    public static List<Integer> toposort(int v,int n,  ArrayList<ArrayList<Integer>> adjlist){

        Stack<Integer> stack=new Stack<>();
        boolean[] visited=new boolean[v];
        for(int i=0;i<v;i++){
            if(!visited[i]){
                dfs(i,visited,adjlist,stack);
            }
        }
        List<Integer> ans=new ArrayList<>();
        while(!stack.isEmpty()){
            ans.add(stack.pop());
        }
        return ans;
    }
    public static void dfs(int node,boolean[] visited,ArrayList<ArrayList<Integer>> adjlist,Stack<Integer> stack){
        visited[node]=true;
        for(int i:adjlist.get(node)){
            if(!visited[i]){
             dfs(i,visited,adjlist,stack);
            }
        }
        stack.push(node);
    }
}
