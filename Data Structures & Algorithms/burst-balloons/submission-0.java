class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;

        // Add virtual boundaries
        int[] balloons = new int[n + 2];

        balloons[0] = 1;
        balloons[n + 1] = 1;

        for (int i = 0; i < n; i++) {
            balloons[i + 1] = nums[i];
        }

        int[][] dp = new int[n + 2][n + 2];

        for (int[] row : dp) Arrays.fill(row, -1);

        return dfs(balloons, 1, n, dp);
    }

    public int dfs(int[] nums, int l, int r, int[][] dp) {

        // Empty interval
        if (l > r) return 0;

        // Previously computed interval
        if (dp[l][r] != -1) return dp[l][r];

        int maxCoins = 0;

        // Explore every balloon as the last balloon
        for (int k = l; k <= r; k++) {

            int left = dfs(nums, l, k - 1, dp);
            int right = dfs(nums, k + 1, r, dp);

            int coins = nums[l - 1] * nums[k] * nums[r + 1];

            maxCoins = Math.max(maxCoins, left + right + coins);
        }

        return dp[l][r] = maxCoins;
    }
}