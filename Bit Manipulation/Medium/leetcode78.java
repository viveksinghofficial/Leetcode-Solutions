//https://leetcode.com/problems/subsets/description/

class Solution {
    List<Integer> current = new ArrayList<>();
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        dfs(0, nums);
        return ans;
    }
    public void dfs(int index, int[] nums){
        if(index == nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }

        //exclude
        dfs(index + 1, nums);

        //include
        current.add(nums[index]);
        dfs(index + 1, nums);
        current.remove(current.size() - 1);
    }
}