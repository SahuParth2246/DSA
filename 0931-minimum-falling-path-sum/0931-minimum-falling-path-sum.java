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

        int left = Integer.MAX_VALUE;
        int right = Integer.MAX_VALUE;

        if (c - 1 >= 0) left = mat[r][c] + solve(memo, mat, r + 1, c - 1);
        int same = mat[r][c] + solve(memo, mat, r + 1, c);
        if (c + 1 < n) right = mat[r][c] + solve(memo, mat, r + 1, c + 1);

        int min = Math.min(left, Math.min(right, same));
        memo[r][c] = min;
        return min;
    }
}