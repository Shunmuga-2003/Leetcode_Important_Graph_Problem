package Graphs.Unionfind;

import java.util.ArrayList;
import java.util.List;

public class NoofIslands2 {
    public boolean isvalid(int row,int col,int rows,int cols){
        if(row>=0 && row<rows && col>=0 && col<cols){
            return true;
        }
        return false;
    }
    public List<Integer> numOfIslands(int rows, int cols, int[][] operators) {
        DisjointSetbysize ds=new DisjointSetbysize(rows*cols);
        List<Integer> ans=new ArrayList<>();
        boolean[][] visited=new boolean[rows][cols];
        int count=0;
        for(int[] op:operators){
            int row=op[0];
            int col=op[1];
            if(visited[row][col]){
                ans.add(count);
                continue;
            }
            visited[row][col]=true;
            count++;
            int[] dr={-1,0,1,0};
            int[] dc={0,1,0,-1};
            for(int it=0;it<4;it++){
                int nrow=row+dr[it];
                int ncol=col+dc[it];
                if(isvalid(nrow,ncol,rows,cols)){
                    if(visited[nrow][ncol]){
                        int node=row*cols+col;
                        int adjnode=nrow*cols+ncol;
                        if(ds.findparent(node)!=ds.findparent(adjnode)){
                            ds.unionBySize(node,adjnode);
                            count--;
                        }
                    }
                }
            }
            ans.add(count);
        }
        return ans;

    }

    public static void main(String[] args) {
        NoofIslands2 sol = new NoofIslands2();

        int rows = 4, cols = 5;
        int[][] operators = {
                {1, 1},
                {0, 1},
                {3, 3},
                {3, 4},
                {1, 2}
        };

        List<Integer> result = sol.numOfIslands(rows, cols, operators);

        System.out.println("Island counts after each operator:");
        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}
