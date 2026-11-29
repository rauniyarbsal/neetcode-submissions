class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;

        for(int x: nums) total += x;

        int [][]dp = new int[nums.length][2 * total + 1];
        for(int []row: dp) Arrays.fill(row, -1);
        
        return findWays(nums, target, 0, 0, dp, total);
    }

    public int findWays(int []nums, int target, int idx, int sum, int [][]dp, int total){
        if(idx >= nums.length){
            if(sum == target) return 1;

            return 0;
        }

        int column = sum + total;

        if(dp[idx][column] != -1) return dp[idx][column];

        //2. case add and subtract
        int add = findWays(nums, target, idx + 1, sum + nums[idx], dp, total);
        int sub = findWays(nums, target, idx + 1, sum - nums[idx], dp, total);

        dp[idx][sum + total] = (add + sub);
        return dp[idx][sum + total];
    }
}
