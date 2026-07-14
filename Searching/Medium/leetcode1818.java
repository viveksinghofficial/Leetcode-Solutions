//https://leetcode.com/problems/minimum-absolute-sum-difference/description/

class Solution {
    public int minAbsoluteSumDiff(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int MOD = 1_000_000_007;

        //sorting copy of nums1
        int[] sorted = nums1.clone();
        Arrays.sort(sorted);

        long total = 0;
        int maxGain = 0;

        for(int i=0; i<n; i++){
            int currentDiff = Math.abs(nums1[i] - nums2[i]);
            total += currentDiff;

            int low = 0;
            int high = n - 1;

            //binary searching in nums1[] to 
            //compute closest element to nums2[i]
            while(low <= high){
                int mid = low + (high - low)/2;

                if(sorted[mid] < nums2[i]){
                    low = mid + 1;
                }
                else{
                    high = mid - 1;
                }
            }

            int best = currentDiff;
            //if the candidate at low
            if(low < n){
                best = Math.min(best, Math.abs(sorted[low] - nums2[i]));
            }

            //if the candidate at low - 1;
            if(low > 0){
                best = Math.min(best, Math.abs(sorted[low-1] - nums2[i]));
            }

            int gain = currentDiff - best;

            maxGain = Math.max(maxGain, gain);
        }
        return (int)((total - maxGain) % MOD);
    }
}