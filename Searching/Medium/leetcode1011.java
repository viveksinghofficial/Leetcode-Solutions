//https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/description/

class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = 0;
        int high = 0;
        int ans = 1;
        //low = maximum package weight
        //high = sum of all package weight
        for(int weight : weights){
            low = Math.max(low, weight);
            high += weight;
        }

        while(low <= high){
            int mid = low + (high - low)/2;

            if(canShip(mid,weights,days)){
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;
    }
    public boolean canShip(int mid, int weights[], int days){
        boolean result = false;
        int sumOfWeights = 0;
        int requiredDays = 1;

        for(int i=0; i<weights.length; i++){
            if(sumOfWeights + weights[i] > mid){
                sumOfWeights = weights[i];
                requiredDays++;
            }
            else{
                sumOfWeights += weights[i];
            }
        }
        if(requiredDays <= days){
            result = true;
        }
        return result;
    }
}