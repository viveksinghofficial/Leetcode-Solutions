//https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/description/

class Solution {
    public int countPrimeSetBits(int left, int right) {
          int countPrime = 0;

        for (int i = left; i <= right; i++) {
            if (isPrime(Integer.bitCount(i))) {
                countPrime++;
            }
        }

        return countPrime;
    }
    public boolean isPrime(int n){
        if(n <= 1){
            return false;
        }

        for(int i = 2; i * i <= n; i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }
}