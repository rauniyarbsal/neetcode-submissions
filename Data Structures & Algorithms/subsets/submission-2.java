class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        findPossibleSubsets(nums, ans, new ArrayList<>(), 0);

        return ans;
    }

    public void findPossibleSubsets(int []nums, List<List<Integer>> ans, List<Integer> tempSet, int idx){
        if(idx >= nums.length){
            ans.add(new ArrayList<>(tempSet));
            return;

        }

        tempSet.add(nums[idx]); // choose

        findPossibleSubsets(nums, ans, tempSet, idx + 1); // consider ele in that particular idx

        tempSet.remove(tempSet.size()-1); // backtrack

        findPossibleSubsets(nums, ans, tempSet, idx + 1); // skip ele in particular idx
    }
}
