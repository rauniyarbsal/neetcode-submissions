class Solution {
    public boolean canPartition(int[] nums) {
        
        int totalSum = 0;

        for(int x: nums){
            totalSum += x;

        }

        if(totalSum % 2 != 0) return false;

        int target = totalSum/2;

        int [][]dp = new int[nums.length][target + 1];

        for(int []row: dp) Arrays.fill(row, -1);

        return checkIfPartition(nums, 0, target, dp);
    }

    public boolean checkIfPartition(int []nums, int idx, int target, int [][]dp){
        if(target == 0){
            return true;

        }

        if(target < 0 || idx >= nums.length) return false;

        if(dp[idx][target] != -1) return dp[idx][target] == 1;

        boolean possible = checkIfPartition(nums, idx + 1, target - nums[idx], dp) || 
        checkIfPartition(nums, idx + 1, target, dp);

        dp[idx][target] = possible ? 1 : 0;

        return possible;
    }
}
/*
What does dp[idx][target] represent?
Your intuition is almost correct. More precisely:

dp[idx][target] represents whether it is possible to form the remaining target using elements from index idx onward.

It doesn't store the remaining target itself. The column index already represents that. It stores the answer to that subproblem.
*/