class Solution {
    public int missingNumber(int[] nums) {
        int sum = 0;

        for(int x: nums) sum += x;

        int findMissingNumber = 0;

        for(int i=0; i <= nums.length; i++) findMissingNumber += i;

        return findMissingNumber - sum;
    }
}
