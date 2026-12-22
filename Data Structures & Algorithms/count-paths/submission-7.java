class Solution {
    public int uniquePaths(int m, int n) {
        int [][]dp = new int[m][n];
        for(int []row: dp) Arrays.fill(row, -1);

        return explorePossiblePaths(m, n, 0, 0, dp);
        
    }

    public int explorePossiblePaths(int m, int n, int i, int j, int [][]dp){
        if(i == m - 1 && j == n - 1) return 1;

        if(i >= m || j >= n) return 0;

        if(dp[i][j] != -1) return dp[i][j];

        int moveRight = explorePossiblePaths(m, n, i, j + 1, dp);
        int moveDown = explorePossiblePaths(m, n, i + 1, j, dp);

        dp[i][j] = moveRight + moveDown;
        return dp[i][j];
    }
}
