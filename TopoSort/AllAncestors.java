package Graphs.TopoSort;

import java.util.*;

public class AllAncestors {
    public static void main(String[] args) {
        int n=8;
        int[][] edgelist={{0,3},{0,4},{1,3},{2,4},{2,7},{3,5},{3,6},{3,7},{4,6}};
        System.out.println(toposort(n,edgelist));
    }
    public static List<List<Integer>> toposort(int v, int[][] edges){
        ArrayList<ArrayList<Integer>> adjlist=new ArrayList<>();
        for(int i=0;i<v;i++){
            adjlist.add(new ArrayList<>());
        }
        for(int[] ed:edges){
            int from=ed[0];
            int to=ed[1];
            adjlist.get(from).add(to);
        }
        Stack<Integer> stack=new Stack<>();
        boolean[] visited=new boolean[v];
        for(int i=0;i<v;i++){
            if(!visited[i]){
                dfs(i,visited,adjlist,stack);
            }
        }
        List<Set<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            ans.add(new HashSet<>());
        }

        while(!stack.isEmpty()) {
            int u = stack.pop();
            for (int it : adjlist.get(u)) {
                ans.get(it).add(u);
                ans.get(it).addAll(ans.get(u));
            }
        }
        List<List<Integer>> ancestors=new ArrayList<>();
        for(int i=0;i<v;i++) {
            List<Integer> temp=new ArrayList<>(ans.get(i));
            Collections.sort(temp);
            ancestors.add(temp);
        }
        return ancestors;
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
