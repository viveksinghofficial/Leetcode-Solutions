//https://leetcode.com/problems/maximum-value-at-a-given-index-in-a-bounded-array/description/ 

class Solution {
    public int maxValue(int n, int index, int maxSum) {
        long low = 1;
        long high = maxSum;
        long answer = 1;

        while (low <= high) {
            long mid = low + (high - low) / 2;

            if (canPlace(mid, index, maxSum, n)) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return (int) answer;
    }

    public boolean canPlace(long peak, int index, long maxSum, int n) {
        long leftCount = index;
        long rightCount = n - index - 1;

        long leftSum = getSum(peak, leftCount);
        long rightSum = getSum(peak, rightCount);

        long total = leftSum + rightSum + peak;

        return total <= maxSum;
    }

    public long getSum(long peak, long count) {

        // Can fill all positions without reaching 1
        if (peak - 1 >= count) {

            long largest = peak - 1;
            long smallest = peak - count;

            return (largest + smallest) * count / 2;
        }

        // Reach 1 before filling all positions
        long decreasingPart = (peak - 1) * peak / 2;

        long remainingOnes = count - (peak - 1);

        return decreasingPart + remainingOnes;
    }
}