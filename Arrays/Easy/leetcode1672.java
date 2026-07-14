//https://leetcode.com/problems/richest-customer-wealth/description/

class Solution {
    public int maximumWealth(int[][] accounts) {
        int maxWealth = 0;
        for(int i=0; i < accounts.length; i++){
            int sumOfRow = 0;
            for(int j=0; j < accounts[i].length; j++){
                sumOfRow += accounts[i][j];
            }
            if(sumOfRow >= maxWealth){
                maxWealth = sumOfRow;
            }
        }
        return maxWealth;
    }
}