//https://leetcode.com/problems/shuffle-the-array/description/

class Solution {
    public int[] shuffle(int[] nums, int n) {
        int shuffle[] = new int[nums.length];
        n = nums.length/2;
        int i = 0;
        int j = n;

        for(int k=0; k<nums.length; k=k+2){
            shuffle[k] = nums[i];
            shuffle[k+1] = nums[j];
            i++;
            j++;
        }
        return shuffle;
    }
}