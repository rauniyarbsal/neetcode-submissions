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

/*
Let:
total = sum of all nums

Then regardless of how we assign + or -, the running sum can only be within:
-total ≤ sum ≤ +total

For example:
nums = [1, 2, 3]
total = 6

possible running-sum range:
-6 ... -2 -1 0 1 2 ... 6

But arrays can't have negative columns, so we shift everything by total:
actual sum       DP column
   -6      →     -6 + 6 = 0
   -3      →     -3 + 6 = 3
    0      →      0 + 6 = 6
   +3      →      3 + 6 = 9
   +6      →      6 + 6 = 12

Therefore we need:
int[][] dp = new int[nums.length][2 * total + 1];

And yes, the meaning of your state becomes:
dp[idx][sum + total] = number of ways to reach the target from this point, given that I'm at index idx and my current running sum is sum.

That's an important distinction: the DP cell isn't storing simply “ways to form this sum.” In your top-down recursion, it stores the answer to the remaining problem from the state (idx, sum).

So:
State:
(idx, runningSum)

Array representation:
dp[idx][runningSum + total]

And your recurrence is:
add = findWays(idx + 1, sum + nums[idx]);
sub = findWays(idx + 1, sum - nums[idx]);

dp[idx][sum + total] = add + sub;

So yes: target determines what final sum we want, while total determines the range of running sums we must be able to represent in the DP table.

For your memoized 2D DP, the state is:
(idx, sum)

There are N possible indices, and sum ranges from -S through +S, which gives 2S + 1 possible sums.

Therefore the number of unique states is:
N × (2S + 1)

Each state is computed once and does constant work, so:
T.C = O(N × S)

Your DP table itself is:
new int[N][2 * S + 1]

so:
DP space        = O(N × S)
Recursion stack = O(N)

Overall S.C     = O(N × S)

So your interview summary is:
Plain recursion:
Time  → O(2^N)
Space → O(N)

Memoization:
Time  → O(N × S)
Space → O(N × S)

S = sum of all nums
*/
