class Solution {
    public boolean isMatch(String s, String p) {
        int[][] dp = new int[s.length() + 1][p.length() + 1];

        for (int[] row : dp) Arrays.fill(row, -1);

        return dfs(s, p, 0, 0, dp);
    }

    public boolean dfs(String s, String p, int i, int j, int[][] dp) {

        // Base case: pattern exhausted
        if (j == p.length()) {
            return i == s.length();
        }

        // Check previously computed state
        if (dp[i][j] != -1) {
            return dp[i][j] == 1;
        }

        boolean match = i < s.length() &&
            (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');

        boolean possible;

        // Case 1: Current character is followed by '*'
        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {

            boolean skip = dfs(s, p, i, j + 2, dp);

            boolean take = match && dfs(s, p, i + 1, j, dp);

            possible = skip || take;

        } else {

            // Case 2: Normal character or '.'
            possible = match && dfs(s, p, i + 1, j + 1, dp);
        }

        // Cache the result
        dp[i][j] = possible ? 1 : 0;

        return possible;
    }
}