class Solution {
    public int countPyramids(int[][] grid) {
     int[][] flipped = new int[grid.length][grid[0].length];
     for(int i=0; i<grid.length; i++){
        flipped[i] = grid[grid.length-1-i].clone();
     }   
     return count(grid) + count(flipped);
    }
    private int count(int[][] G){
        int m = G.length;
        int n = G[0].length;
        int[][] dp = new int[m][n];
        int ans = 0;
        for(int r=0; r<m; r++){
            for(int c = 0; c<n; c++){
                if(G[r][c] == 1){
                    if(r > 0 && c > 0 && c<n-1){
                        dp[r][c] = 1 + Math.min(
                            // dp[r-1][c],Math.min(dp[r-1],[r-1][c+1]));
                            dp[r-1][c], Math.min(dp[r-1][c-1], dp[r-1][c+1]));
                        ans += dp[r][c] -1;
                    }
                    else{
                        dp[r][c] =1;
                    }
                }
            }
        }
        return ans;
    }
}