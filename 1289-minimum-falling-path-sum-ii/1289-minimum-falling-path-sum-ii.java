class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        Integer[][] memo = new Integer[n][n];
        int ans = Integer.MAX_VALUE;
        for (int c = 0; c < n; c++) {
            ans = Math.min(ans, solve(memo, matrix, 0, c));
        }
        return ans;
    }

    public int solve(Integer[][] memo, int[][] mat, int r, int c) {
        int n = mat.length;
        if (r == n - 1) return mat[r][c];
        if (memo[r][c] != null) return memo[r][c];

        int min = Integer.MAX_VALUE;
        for (int j = 0; j < n; j++) {
            if (j == c) continue;
            min = Math.min(min, mat[r][c] + solve(memo, mat, r + 1, j));
        }

        return memo[r][c] = min;
    }
}