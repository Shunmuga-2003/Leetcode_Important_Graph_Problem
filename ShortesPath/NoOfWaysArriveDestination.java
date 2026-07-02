package Graphs.ShortesPath;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

class Ways{
    int distance;
    int node;
    public Ways(int distance,int node){
        this.distance=distance;
        this.node=node;
    }
}
public class NoOfWaysArriveDestination {
    public static void main(String[] args) {
        int n=7;
        int[][] roads={{0,6,7},{0,1,2},{1,2,3},{1,3,3},{6,3,3},{3,5,1},{6,5,1},{2,5,1},{0,4,5},{4,6,2}};
        System.out.println(countpaths(roads,n));
    }
    public static int countpaths(int[][] roads,int n){
        ArrayList<ArrayList<Ways>> adjlist=new ArrayList<>();
        for(int i=0;i<n;i++){
            adjlist.add(new ArrayList<>());
        }
        for(int[] it:roads){
            int from=it[0];
            int to=it[1];
            int dist=it[2];
            adjlist.get(from).add(new Ways(dist,to));
            adjlist.get(to).add(new Ways(dist,from));
        }
        int[] distance=new int[n];
        int[] ways=new int[n];
        Arrays.fill(distance,Integer.MAX_VALUE);
        Arrays.fill(ways,0);
        distance[0]=0;
        ways[0]=1;
        PriorityQueue<Ways> pq=new PriorityQueue<>(Comparator.comparingInt(a -> a.distance));
        pq.add(new Ways(0,0));
        while (!pq.isEmpty()){
            Ways current=pq.poll();
            int node=current.node;
            int dist=current.distance;
            for(Ways edge: adjlist.get(node)){
                int wt= edge.distance;
                int neighbour= edge.node;
                if(wt+dist<distance[neighbour]){
                    distance[neighbour]=wt+dist;
                    pq.add(new Ways(distance[neighbour],neighbour));
                    ways[neighbour]=ways[node];
                } else if (wt+dist==distance[neighbour]) {
                    ways[neighbour]=ways[neighbour]+ways[node];
                }
            }
        }

        return ways[n-1];
    }
}
