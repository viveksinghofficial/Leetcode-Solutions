//https://leetcode.com/problems/counting-bits/description/

class Solution {
    public int[] countBits(int n) {
        int result[] = new int[n+1];

        for(int i = 0; i <= n; i++){
            int count = 0;
            int num  = i;
            while(num > 0){
                int bit = num & 1;
                if(bit == 1){
                    count++;
                }
                num = num >> 1;
            }
            result[i] = count;
        }
        return result;
    }
}