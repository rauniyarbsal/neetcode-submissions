class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(candidates);

        findCombination(candidates, target, ans, new ArrayList<>(), 0);

        return ans;
    }

    public void findCombination(int []nums, int target, List<List<Integer>> ans, List<Integer> tempSet, int idx){
        if(target == 0){
            ans.add(new ArrayList<>(tempSet));
            return;

        }
        
        if(target < 0 || idx >= nums.length) return;

        for(int i=idx; i < nums.length; i++){
            if(i > idx && nums[i] == nums[i-1]) continue;

            tempSet.add(nums[i]);

            findCombination(nums, target - nums[i], ans, tempSet, i + 1);

            tempSet.remove(tempSet.size()-1);
        }
    }
}
