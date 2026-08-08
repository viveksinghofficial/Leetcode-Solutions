//https://leetcode.com/problems/single-number/description/

class Solution {
    public int singleNumber(int[] nums) {
        int unique = 0;

        for(int num : nums){
            unique ^= num;
        }
        return unique;
    }
}