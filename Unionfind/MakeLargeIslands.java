package Graphs.Unionfind;

import java.util.HashSet;

public class MakeLargeIslands {
    public boolean isvalid(int row, int col, int n) {
        return row >= 0 && row < n && col >= 0 && col < n;
    }

    public int largestIsland(int[][] grid) {
        int n = grid.length;
        DisjointSetbysize ds = new DisjointSetbysize(n * n);

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        // Step 1: Union all adjacent 1s
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] == 0) continue;
                for (int cnt = 0; cnt < 4; cnt++) {
                    int nrow = row + dr[cnt];
                    int ncol = col + dc[cnt];
                    if (isvalid(nrow, ncol, n) && grid[nrow][ncol] == 1) {
                        int cellno = row * n + col;
                        int adjcellno = nrow * n + ncol;
                        ds.unionBySize(cellno, adjcellno);
                    }
                }
            }
        }

        int max = 0;

        // Step 2: Try converting each 0 to 1 and calculate max island
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] == 1) continue;

                HashSet<Integer> set = new HashSet<>();
                for (int cnt = 0; cnt < 4; cnt++) {
                    int nrow = row + dr[cnt];
                    int ncol = col + dc[cnt];
                    if (isvalid(nrow, ncol, n) && grid[nrow][ncol] == 1) {
                        set.add(ds.findparent(nrow * n + ncol));
                    }
                }
                int sizetotal = 0;
                for (Integer root : set) {
                    sizetotal += ds.size[root];
                }
                max = Math.max(max, sizetotal + 1);
            }
        }

        // Step 3: In case the grid is already full of 1s
        for (int c = 0; c < n * n; c++) {
            if (ds.findparent(c) == c) {
                max = Math.max(max, ds.size[c]);
            }
        }

        return max;
    }

    public static void main(String[] args) {
        MakeLargeIslands sol=new MakeLargeIslands();
        int[][] grid1 = {
                {1, 0},
                {0, 1}
        };
        System.out.println("Largest Island (grid1): " + sol.largestIsland(grid1));
        // Expected: 3 (flip one zero to connect 2 ones)

        int[][] grid2 = {
                {1, 1},
                {1, 0}
        };
        System.out.println("Largest Island (grid2): " + sol.largestIsland(grid2));
        // Expected: 4 (flip the last zero)

        int[][] grid3 = {
                {1, 1},
                {1, 1}
        };
        System.out.println("Largest Island (grid3): " + sol.largestIsland(grid3));
        // Expected: 4 (already full island)

        int[][] grid4 = {
                {0, 0},
                {0, 0}
        };
        System.out.println("Largest Island (grid4): " + sol.largestIsland(grid4));
        // Expected: 1 (can flip any zero)
    }
}

