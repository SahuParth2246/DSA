class Solution {
    public int longestIncreasingPath(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        int max = -1;
        int memo [][] = new int [n][m];
        for(int i = 0;i<n;i++){
            Arrays.fill(memo[i],-1);
        }
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                max = Math.max(max,solve(memo,mat,Integer.MIN_VALUE,i,j));
            }
        }
        return max;


    }
    public int solve(int [][] memo,int[][] mat ,int prev,int r,int c){
        if(r<0||r>=mat.length||c<0||c>=mat[0].length)return 0;
        if(prev>=mat[r][c])return 0;
        if(memo[r][c]!=-1)return memo[r][c];
        int left = 1+solve(memo,mat,mat[r][c],r,c-1);
        int right = 1+solve(memo,mat,mat[r][c],r,c+1);
        int top = 1+solve(memo,mat,mat[r][c],r+1,c);
        int bottom = 1+solve(memo,mat,mat[r][c],r-1,c);
        int max = Math.max(left,Math.max(right,Math.max(top,bottom)));
        memo[r][c]=max;
        return max;
        
        
    }
}