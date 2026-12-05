class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();

        findCombination(nums, target, ans, new ArrayList<>(), 0);

        return ans;
    }

    public void findCombination(int []nums, int target, List<List<Integer>>ans, List<Integer> tempSet, int idx){

        if(target < 0 || idx >= nums.length) return;

        if(target == 0){
            ans.add(new ArrayList<>(tempSet));
            return;

        }

        tempSet.add(nums[idx]);

        findCombination(nums, target - nums[idx], ans, tempSet, idx); // consider same ele 

        tempSet.remove(tempSet.size()-1);

        findCombination(nums, target, ans, tempSet, idx + 1); // go to next idx
    }
}
