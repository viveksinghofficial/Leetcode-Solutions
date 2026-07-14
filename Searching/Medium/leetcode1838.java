//https://leetcode.com/problems/frequency-of-the-most-frequent-element/description/

class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);

        int ans = 1;
        long sum = 0;
        int left = 0;

        for(int right = 0; right<nums.length; right++){
            int target = nums[right];

            //computing sum of current window
            sum += target;

            //cost = target * windowSize - sum
            //if cost > k, we move left pointer
            while((long)target * (right - left + 1) - sum > k){
                sum -= nums[left];
                left++;
            }
            //current window is valid
            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }
}