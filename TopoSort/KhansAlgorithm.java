package Graphs.TopoSort;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
public class KhansAlgorithm {
    public static void main(String[] args) {
        int V = 4;
        int E = 3;
        int[][] edges = {{3, 0}, {1, 0}, {2, 0}};

        ArrayList<ArrayList<Integer>> adjlist = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adjlist.add(new ArrayList<>());
        }
        for (int[] ed : edges) {
            int from = ed[0];
            int to = ed[1];
            adjlist.get(from).add(to);
        }

        System.out.println(khan(V, E, adjlist));
    }

    public static List<Integer> khan(int v, int e, ArrayList<ArrayList<Integer>> adjlist) {
        List<Integer> ans = new ArrayList<>();
        int[] indegree = new int[v];

        // Step 1: Compute indegree
        for (int i = 0; i < v; i++) {
            for (int it : adjlist.get(i)) {
                indegree[it]++;
            }
        }

        // Step 2: Add nodes with indegree 0 to queue
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < v; i++) {
            if (indegree[i] == 0) {
                queue.add(i);   // ✅ fix here
            }
        }

        // Step 3: Process queue
        while (!queue.isEmpty()) {
            int node = queue.poll();
            ans.add(node);

            for (int i : adjlist.get(node)) {
                indegree[i]--;
                if (indegree[i] == 0) {
                    queue.add(i);   // ✅ fix here
                }
            }
        }
        return ans;
    }
}
