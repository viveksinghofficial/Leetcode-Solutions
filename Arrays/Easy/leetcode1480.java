//https://leetcode.com/problems/running-sum-of-1d-array/description/

class Solution {
    public int[] runningSum(int[] nums) {
        int runningSum[] = new int[nums.length];
        int count = 0;
        for(int i=0; i<nums.length; i++){
           if(count < nums.length && count == 0){
             runningSum[i] = nums[i];
             count++;
           }
           else if(count < nums.length){
            int sum = runningSum[i-1] + nums[i];
            runningSum[i] = sum;
           }
           else{
            break;
           }
        }
        return runningSum;
    }
}