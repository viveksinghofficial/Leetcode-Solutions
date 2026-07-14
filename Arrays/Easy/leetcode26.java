//https://leetcode.com/problems/remove-duplicates-from-sorted-array/description/

class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length == 0){
            return 0;
        }

        int i = 0; //i pointer to track the position of last unique element
        for(int j=1; j<nums.length; j++){ //j pointer to scan the array
           if(nums[i] != nums[j]){
              i++;
              nums[i] = nums[j];
           }
        }
        return i+1; 
    }
}