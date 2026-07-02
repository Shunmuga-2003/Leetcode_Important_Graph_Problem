package Graphs.Unionfind;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class RedundantConnection {
    public static void main(String[] args) {
        int[][] edges={
                {1,2},{2,3},{3,4},{1,4},{1,5}
        };
        int[] ans=redundantconnection(edges);
        System.out.println(Arrays.toString(ans));
    }
    public static int[] redundantconnection(int[][] edges){
        int n= edges.length;
        int m=edges[0].length;
        DisjointSetbysize dsu=new DisjointSetbysize(n);
        for(int[] ed:edges){
            if(dsu.findparent(ed[0])!=dsu.findparent(ed[1])){
                dsu.unionBySize(ed[0],ed[1] );
            }
            else{
                return new int[]{ed[0],ed[1]};
            }
        }
        return new int[]{-1, -1};
    }
}
