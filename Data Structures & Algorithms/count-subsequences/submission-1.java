class Solution {
    public int numDistinct(String s, String t) {
        int [][]dp = new int[s.length()][t.length()];

        for(int []row: dp) Arrays.fill(row, -1);
        
        return exploreWays(s, t, 0, 0, dp);
    }

    public int exploreWays(String s, String t, int i, int j, int [][]dp){
        if(j == t.length()) return 1;

        if(i == s.length()) return 0;

        if(dp[i][j] != -1) return dp[i][j];

        int take = (s.charAt(i) == t.charAt(j)) ? exploreWays(s, t, i + 1, j + 1, dp) : 0;
        int skip = exploreWays(s, t, i + 1, j, dp);

        dp[i][j] =  take + skip;
        return dp[i][j];
    }
}
