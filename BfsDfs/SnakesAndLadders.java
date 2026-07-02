package Graphs.BfsDfs;

import java.util.LinkedList;
import java.util.Queue;

public class SnakesAndLadders {
    public static void main(String[] args) {
        int[][] board = {
                {-1, -1, -1, -1, -1, -1},
                {-1, -1, -1, -1, -1, -1},
                {-1, -1, -1, -1, -1, -1},
                {-1, 35, -1, -1, 13, -1},
                {-1, -1, -1, -1, -1, -1},
                {-1, 15, -1, -1, -1, -1}
        };
        int n=board.length;
        int m=board[0].length;
        System.out.println(snakesAndLadders(board,n,m));
    }
    public static int snakesAndLadders(int[][] board,int n,int m){
        int[] delRow={-1,0,1,0};
        int[] delCol={0,1,0,-1};
        boolean[] visited=new boolean[n*n+1];
        Queue<Pair1> queue=new LinkedList<>();
        queue.add(new Pair1(1,0));
        visited[1]=true;
        while(!queue.isEmpty()){
            Pair1 temp=queue.poll();
            int vertex=temp.vertex;
            int cost=temp.cost;
            if(vertex==n*n) return cost;
            for(int dice=1;dice<=6;dice++) {
                int node = vertex + dice;
                if(node>n*n) continue;;
                int[] pos = findPosition(node, n);
                int row = pos[0];
                int col = pos[1];
                if (board[row][col] != -1) {
                    node = board[row][col];
                }
                if (!visited[node]) {
                    visited[node] = true;
                    queue.offer(new Pair1(node, cost + 1));
                }
            }
        }
        return -1;
    }
    public static int[] findPosition(int node, int n) {
        node = node - 1;

        int r = node / n;
        int c = node % n;

        int row = n - r - 1;
        int col = (r % 2 == 0) ? c : (n - c - 1);

        return new int[]{row, col};
    }
}
class Pair1{
    int vertex;
    int cost;
    public Pair1(int vertex,int cost){
        this.vertex=vertex;
        this.cost=cost;
    }
}
