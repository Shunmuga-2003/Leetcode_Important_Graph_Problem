package Graphs.BfsDfs;
import java.util.*;
public class NoOfEnclaves {
    public static void main(String[] args) {
        int[][] grid={{0,0,0,0},{1,0,1,0},{0,1,1,0},{0,0,0,0}};
        int n=grid.length;
        int m=grid[0].length;
        int ans=noOfEnclaves(grid);
         System.out.println(ans);
    }
    public static int noOfEnclaves(int[][] grid){
        int[] delRow={-1,0,1,0};
        int[] delCol={0,1,0,-1};
        int n=grid.length;
        int m= grid[0].length;
        boolean[][] visited=new boolean[n][m];
        Queue<Pair> queue=new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(i==0 || j==0 || i==n-1 || j==m-1){
                    if(!visited[i][j] && grid[i][j]==1){
                        visited[i][j]=true;
                        queue.add(new Pair(i,j));
                    }
                }
            }
        }
        while(!queue.isEmpty()){
            Pair temp=queue.poll();
            int row=temp.row;
            int col=temp.col;
            for(int i=0;i<4;i++){
                int nRow=row+delRow[i];
                int nCol=col+delCol[i];
                if(nRow>=0 && nRow<n && nCol>=0 &&  nCol<m && !visited[nRow][nCol] && grid[nRow][nCol]==1){
                    visited[nRow][nCol]=true;
                    queue.add(new Pair(nRow,nCol));
                }
            }
        }
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visited[i][j] && grid[i][j]==1){
                    count++;
                }
            }
        }
        return count;
    }
}
class Pair{
    int row;
    int col;
    public Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}
