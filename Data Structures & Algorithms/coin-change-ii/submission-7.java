class Solution {
    public int change(int amount, int[] coins) {
        int []dp = new int[amount + 1];
        dp[0] = 1;

        for(int coin: coins){

            for(int currAmt = coin; currAmt <= amount; currAmt++){
                dp[currAmt] += dp[currAmt - coin];

            }
        }

        return dp[amount];
    }
}
