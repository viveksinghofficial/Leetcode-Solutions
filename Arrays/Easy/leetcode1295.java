//https://leetcode.com/problems/find-numbers-with-even-number-of-digits/description/

class Solution {
    public int findNumbers(int[] nums) {
        int countEven = 0;
        for(int i=0; i<nums.length; i++){
            int count=0;
            int num  = nums[i];
            while(num > 0){
               count++;
               num = num / 10;
            }
            if(count % 2 == 0){
                countEven++;
            }
        }
        return countEven;
    }
}