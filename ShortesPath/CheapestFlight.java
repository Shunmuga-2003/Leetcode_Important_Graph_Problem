package Graphs.ShortesPath;

import java.util.*;
class pair1{
    int node;
    int distance;
    public pair1(int node,int distance) {
        this.node = node;
        this.distance = distance;
    }
}
class Tuple{
    int stops;
    int node;
    int price;
    public Tuple(int stops,int node,int price){
        this.stops=stops;
        this.node=node;
        this.price=price;
    }
}
public class CheapestFlight {
    public static void main(String[] args) {
        int n=4;
        int[][] flights={{0, 1, 100}, {1, 2, 100},{2, 0, 100},{1, 3, 600}, {2, 3, 200}};
        int src=0;
        int dest=2;
        int k=1;
        System.out.println(findCheapestPrice(n,flights,src,dest,k));
    }
    public static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<pair1>> adjlist=new ArrayList<>();
        for(int i=0;i<4;i++){
            adjlist.add(new ArrayList<>());
        }
        for(int[] flight: flights){
            adjlist.get(flight[0]).add(new pair1(flight[1],flight[2]));
        }
        int[] distancearray=new int[n];
        Arrays.fill(distancearray,Integer.MAX_VALUE);
        distancearray[src]=0;
        Queue<Tuple> queue=new LinkedList<>();
        queue.add(new Tuple(0,src,0));
        while (!queue.isEmpty()){
            Tuple temp=queue.poll();
            int stop= temp.stops;
            int node= temp.node;
            int price= temp.price;

            if(stop>k) continue;
            for(pair1 it:adjlist.get(node)){
                int adjnode=it.node;
                int dist=it.distance;
                if(dist+price<distancearray[adjnode] && stop<k+1){
                    distancearray[adjnode]=dist+price;
                    queue.add(new Tuple(stop+1,adjnode,dist+price));
                }
            }
        }
        if(distancearray[dst]==Integer.MAX_VALUE){
            return -1;
        }
        return distancearray[dst];
    }
}
