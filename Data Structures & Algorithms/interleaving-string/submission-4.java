class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        if(s1.length() + s2.length() != s3.length()) return false;

        int [][]dp = new int[s1.length() + 1][s2.length() + 1];

        for(int []row: dp) Arrays.fill(row, -1);

        return dfs(s1, s2, s3, 0, 0, dp);
    }

    public boolean dfs(String s1, String s2, String s3, int i, int j, int [][]dp){
        if(i + j == s3.length()) return true;

        if(dp[i][j] != -1) return dp[i][j] == 1;

        boolean takeS1 = false, takeS2 = false;

        if(i < s1.length() && s1.charAt(i) == s3.charAt(i + j)){
            takeS1 = dfs(s1, s2, s3, i + 1, j, dp);

        }
        
        if(!takeS1 && j < s2.length() && s2.charAt(j) == s3.charAt(i + j)){
            takeS2 = dfs(s1, s2, s3, i, j + 1, dp);

        }

        dp[i][j] = (takeS1 || takeS2) ? 1 : 0;

        return takeS1 || takeS2;
    }
}
