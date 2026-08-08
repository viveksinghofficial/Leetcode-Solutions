//https://leetcode.com/problems/number-complement/description/

class Solution {
    public int findComplement(int num) {
       int k = 0;
       int temp = num;

       while(temp > 0){
         k++;
         temp = temp >> 1;
       }

       int mask = (1 << k) - 1;
       return mask ^ num;
    }
}