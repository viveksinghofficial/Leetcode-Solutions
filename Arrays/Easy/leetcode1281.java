//https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/description/

class Solution {
    public int subtractProductAndSum(int n) {
        int sum = 0;
        int product = 1;

        while(n>0){
            int rem = n % 10;
            sum += rem;
            product *= rem;
            n = n/10;
        }
        int diff = product - sum;
        return diff;
    }
}