//https://leetcode.com/problems/divide-two-integers/description/

class Solution {
    public int divide(int dividend, int divisor) {
        if(dividend == Integer.MIN_VALUE && divisor == -1){
            return Integer.MAX_VALUE;
        }
        //determinie sign
        boolean negative = (dividend < 0) ^ (divisor < 0);

        //work with positive long values
        long remaining = Math.abs((long)dividend);
        long div = Math.abs((long) divisor);
        long ans = 0;

        while(remaining >= div){
            int k = 0;

            while(((long)div << (k + 1)) <= remaining){
                k++;
            }

            remaining -= div << k;
            ans += (1 << k);
        }
        if(negative){
            ans = -ans;
        }

        return (int)ans;
    }
}