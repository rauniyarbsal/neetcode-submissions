class Solution {

    public int longestIncreasingPath(int[][] matrix) {
        int [][]dp = new int[matrix.length][matrix[0].length];

        int ans = 0;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                ans = Math.max(ans, dfs(matrix, i, j, dp));

            }
        }

        return ans;
    }

    public int dfs(int[][] matrix, int row, int col, int [][]dp) {
        if(dp[row][col] != 0) return dp[row][col];

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}

        };

        int maxLen = 1;

        for (int[] dir : directions) {
            int newRow = row + dir[0];
            int newCol = col + dir[1];

            if (newRow < 0 || newCol < 0 || newRow >= matrix.length || newCol >= matrix[0].length) {
                continue;

            }

            if(matrix[newRow][newCol] > matrix[row][col]){
                int pathLen = 1 + dfs(matrix, newRow, newCol, dp);
                maxLen = Math.max(maxLen, pathLen);

            }
            

        }

        dp[row][col] = maxLen;
        return dp[row][col];
    }
}
