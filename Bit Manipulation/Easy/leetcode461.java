//https://leetcode.com/problems/hamming-distance/description/

class Solution {
    public int hammingDistance(int x, int y) {
        int res = x^y;
        int pos = 0;

        while(res > 0){
            int bit = res & 1;
            if(bit == 1){
                pos++;
            }
            res = res >> 1;
        }
        return pos;
    }
}