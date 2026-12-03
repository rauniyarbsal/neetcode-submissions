class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(nums);

        findPossibleSubsets(nums, ans, new ArrayList<>(), 0);

        return ans;
    }

    public void findPossibleSubsets(int []nums, List<List<Integer>> ans, List<Integer> tempSet, int idx){

        if(ans.contains(new ArrayList<>(tempSet))) return;

        ans.add(new ArrayList<>(tempSet));

        for(int i=idx; i < nums.length; i++){

            tempSet.add(nums[i]);

            findPossibleSubsets(nums, ans, tempSet, i + 1);

            tempSet.remove(tempSet.size()-1);
        }
    }
}
