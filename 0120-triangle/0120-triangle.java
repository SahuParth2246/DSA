class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        Integer[][] memo = new Integer[n][n];
        return solve(memo, triangle, 0, 0);
    }

    public int solve(Integer[][] memo, List<List<Integer>> t, int i, int j) {
        if (i == t.size() - 1) return t.get(i).get(j);
        if (memo[i][j] != null) return memo[i][j];

        int same = t.get(i).get(j) + solve(memo, t, i + 1, j);
        int right = t.get(i).get(j) + solve(memo, t, i + 1, j + 1);

        return memo[i][j] = Math.min(same, right);
    }
}