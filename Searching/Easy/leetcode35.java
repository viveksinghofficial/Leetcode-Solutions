//https://leetcode.com/problems/search-insert-position/description/

class Solution {
    public int searchInsert(int[] nums, int target) {
        int var = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] == target){
                var = i;
                return var;
            }
            if(nums[i] < target){
                var = i+1;
            }
        }
        return var;
    }
}