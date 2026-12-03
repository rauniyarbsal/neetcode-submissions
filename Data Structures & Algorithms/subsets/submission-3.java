class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        findPossibleSubsets(nums, ans, new ArrayList<>(), 0);

        return ans;
    }

    public void findPossibleSubsets(int []nums, List<List<Integer>> ans, List<Integer> tempSet, int idx){
        ans.add(new ArrayList<>(tempSet));

        for(int i=idx; i < nums.length; i++){
            tempSet.add(nums[i]);

            findPossibleSubsets(nums, ans, tempSet, i + 1);

            tempSet.remove(tempSet.size()-1);
        }
    }
}
