// https://leetcode.com/problems/find-kth-bit-in-nth-binary-string/description/ 

class Solution {
    public char findKthBit(int n, int k) {
        return find(n, k);
    }
    private char find(int n, int k){
        if(n == 1){
            return '0';
        }

        int length = (1 << n) - 1; //2^n - 1
        int mid = length / 2 + 1;

        if(k == mid){
            return '1';
        }

        if(k < mid){
            return find(n-1, k);
        }

        char answer = find(n-1, length - k + 1);
        return answer == '0' ? '1' : '0';
    }
}