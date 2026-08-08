//https://leetcode.com/problems/sum-of-all-subset-xor-totals/description/

class Solution {
    int sum = 0;
    public int subsetXORSum(int[] nums) {
        dfs(nums, 0 ,0);
        return sum;
    }
    private void dfs(int[] nums, int index, int currentXor){
        if(index == nums.length){
            sum += currentXor;
            return;
        }

        //Exclude current element
        dfs(nums, index + 1, currentXor);

        //include current element
        dfs(nums, index + 1, currentXor ^ nums[index]);
        
    }
}