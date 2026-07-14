//https://leetcode.com/problems/arranging-coins/description/

class Solution {
    public int arrangeCoins(int n) {
        int row = 1;
        int count = 0;

        while(row <= n){
            n = n - row;
            count++;
            row++;
        }
        return count;
    }
}