class Solution {
    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][][] memo = new int[n][m][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                Arrays.fill(memo[i][j], -1);
            }
        }
        return solve(0, 0, m - 1, memo, grid);
    }

    public int solve(int r1, int c1, int c2, int[][][] memo, int[][] grid) {
        if (c1 < 0 || c1 >= grid[0].length || c2 < 0 || c2 >= grid[0].length) return Integer.MIN_VALUE;
        if (r1 == grid.length - 1) {
            if (c1 == c2) return grid[r1][c1];
            else return grid[r1][c1] + grid[r1][c2];
        }
        if (memo[r1][c1][c2] != -1) return memo[r1][c1][c2];

        int max = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (c1 == c2) {
                    max = Math.max(max, grid[r1][c1] + solve(r1 + 1, c1 + i, c2 + j, memo, grid));
                } else {
                    max = Math.max(max, grid[r1][c1] + grid[r1][c2] + solve(r1 + 1, c1 + i, c2 + j, memo, grid));
                }
            }
        }

        memo[r1][c1][c2] = max;
        return max;
    }
}