class Solution {
    public int change(int amount, int[] coins) {
        int [][]dp = new int[coins.length][amount+1];
        for(int []row: dp) Arrays.fill(row, -1);
        
        return findCombo(amount, coins, 0, dp);
    }

    public int findCombo(int remAmt, int []coins, int idx, int [][]dp){
        if(remAmt < 0 || idx >= coins.length) return 0;

        if(remAmt == 0) return 1;

        if(dp[idx][remAmt] != -1) return dp[idx][remAmt];

        int take = 0 + findCombo(remAmt - coins[idx], coins, idx, dp);
        int skip = findCombo(remAmt, coins, idx + 1, dp);

        dp[idx][remAmt] = (take + skip);
        return dp[idx][remAmt];
    }
}
