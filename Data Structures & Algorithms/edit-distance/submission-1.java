class Solution {
    public int minDistance(String word1, String word2) {
        int [][]dp = new int[word1.length()][word2.length()];
        for(int []row: dp) Arrays.fill(row, -1);
        
        return dfs(word1, word2, 0, 0, dp);
    }

    public int dfs(String word1, String word2, int i, int j, int [][]dp){
        if(i == word1.length()){ //source string exhausted
            return word2.length() - j;

        }

        if(j == word2.length()){ // target string exhausted
            return word1.length() - i;

        }

        if(dp[i][j] != -1) return dp[i][j];

        if(word1.charAt(i) == word2.charAt(j)){

            dp[i][j] = dfs(word1, word2, i + 1, j + 1, dp);
            return dp[i][j];
        }

        int insert = 1 + dfs(word1, word2, i, j + 1, dp);
        int replace = 1 + dfs(word1, word2, i + 1, j + 1, dp);
        int delete = 1 + dfs(word1, word2, i + 1, j, dp);

        dp[i][j] = Math.min(insert, Math.min(replace, delete));
        return dp[i][j];
    }
}
