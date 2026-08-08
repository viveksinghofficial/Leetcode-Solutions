//https://leetcode.com/problems/binary-gap/description/

class Solution {
    public int binaryGap(int n) {
        int position = 0;
        int lastOnePosition = -1;
        int maxGap = 0;

        while(n > 0){
            int bit = n & 1;
            if(bit == 1){
                if(lastOnePosition != -1){
                    int gap = position - lastOnePosition;
                    maxGap = Math.max(maxGap, gap);
                }
                lastOnePosition = position;
            }
            position++;
            n >>= 1;
        }
        return maxGap;
    }
}