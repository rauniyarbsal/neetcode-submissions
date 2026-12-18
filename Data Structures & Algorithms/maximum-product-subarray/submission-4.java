class Solution {
    public int maxProduct(int[] nums) {
        int currMax = nums[0], currMin = nums[0];
        int ans = nums[0];

        for(int i=1; i < nums.length; i++){
            int x = nums[i];

            int prevMax = currMax;
            int prevMin = currMin;


            int startFresh = x;
            int extendMax = prevMax * x;
            int extendMin = prevMin * x;

            currMax = Math.max(startFresh, Math.max(extendMax, extendMin));
            currMin = Math.min(startFresh, Math.min(extendMax, extendMin));

            ans = Math.max(ans, currMax);
        }

        return ans;
    }
}
