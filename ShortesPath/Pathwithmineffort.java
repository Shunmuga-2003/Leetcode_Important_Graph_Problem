package Graphs.ShortesPath;

import java.util.Arrays;
import java.util.PriorityQueue;

class cell{
    int diff;
    int row;
    int col;
    public  cell(int diff,int row,int col){
        this.diff=diff;
        this.row=row;
        this.col=col;
    }
}
public class Pathwithmineffort {
    public static void main(String[] args) {
        int[][] heights = {
                {1, 2, 2},
                {3, 8, 2},
                {5, 3, 5}
        };
        System.out.println(mineffort(heights));
    }

    private static int mineffort(int[][] heights) {
        int n= heights.length;
        int[][] distancematrix=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                distancematrix[i][j]=Integer.MAX_VALUE;
            }
        }
        distancematrix[0][0]=0;
        PriorityQueue<cell> pq=new PriorityQueue<>((a,b)->a.diff-b.diff);
        pq.add(new cell(0,0,0));
        int[] delrow={-1,0,1,0};
        int[] delcol={0,1,0,-1};
        while (!pq.isEmpty()){
            cell temp=pq.poll();
            int w=temp.diff;
            int r= temp.row;
            int c=temp.col;
            if(r==n-1 && c==n-1) return  w;
            for(int i=0;i<4;i++){
                int nrow=r+delrow[i];
                int ncol=c+delcol[i];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<n){
                    int neweffort=Math.max(w,Math.abs(heights[nrow][ncol]-heights[r][c]));
                    if(neweffort<distancematrix[nrow][ncol]){
                        distancematrix[nrow][ncol]=neweffort;
                        pq.add(new cell(distancematrix[nrow][ncol],nrow,ncol));
                    }
                }
            }
        }
        return -1;
    }
}
