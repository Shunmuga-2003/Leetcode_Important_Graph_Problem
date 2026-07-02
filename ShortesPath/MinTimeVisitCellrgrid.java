package Graphs.ShortesPath;
import java.util.PriorityQueue;
class visit{
    int time;
    int row;
    int col;
    public visit(int time,int row,int col){
        this.time=time;
        this.row=row;
        this.col=col;
    }
}
public class MinTimeVisitCellrgrid {
    static int[] delrow={-1,0,1,0};
    static int[] delcol={0,1,0,-1};
    public static void main(String[] args) {
        int[][] grid={{0,1,3,2},{5,1,2,5},{4,3,8,6}};
        int n=grid.length;
        int m=grid[0].length;
        System.out.println(mintimegridvisit(grid,n,m));
    }
    public static int mintimegridvisit(int[][] grid,int n,int m){
        if(grid[0][1]!=1 && grid[1][0]!=1) return -1;
        PriorityQueue<visit> pq=new PriorityQueue<>((a,b)->a.time-b.time);
        pq.add(new visit(0,0,0));
        int[][] distarray=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                distarray[i][j]=Integer.MAX_VALUE;
            }
        }
        distarray[0][0]=0;
        while (!pq.isEmpty()){
            visit curr=pq.poll();
            int row=curr.row;
            int col=curr.col;
            int time= curr.time;
            if(row==n-1 && col==m-1) return time;
            for(int i=0;i<4;i++){
                int nrow=row+delrow[i];
                int ncol=col+delcol[i];
                if(nrow<n && ncol<m && nrow>=0 && ncol>=0){
                    int newtime=time+1;
                    if(newtime<grid[nrow][ncol]){
                        int wait=grid[nrow][ncol]-newtime;
                        if(wait%2==1){
                            newtime=grid[nrow][ncol]+1;
                        }
                        else{
                            newtime=grid[nrow][ncol];
                        }
                    }
                    if(newtime< distarray[nrow][ncol]){
                        distarray[nrow][ncol]=newtime;
                        pq.add(new visit(newtime,nrow,ncol));
                    }
                }
            }

        }
        return -1;
    }
}
