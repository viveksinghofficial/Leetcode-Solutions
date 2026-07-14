//https://leetcode.com/problems/squares-of-a-sorted-array/description/

class Solution {
    public int[] sortedSquares(int[] nums) {
        int i = 0;
        for(int num : nums){
            num *= num;
            nums[i] = num;
            i++;
        }
        Arrays.sort(nums);
        return nums;
    }
}