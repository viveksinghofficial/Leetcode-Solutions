//https://leetcode.com/problems/matrix-diagonal-sum/description/

class Solution {
    public int diagonalSum(int[][] mat) {
        int sum = 0;

        int i=0;
        int j=mat.length-1;
        for(int row=0; row<mat.length; row++){
            for(int col=0; col<mat.length; col++){

                if(mat.length % 2 == 0){
                    if(row == col){
                        sum += mat[row][col];
                    }
                    if(row == i && col == j){
                        sum += mat[row][col];
                        i++;
                        j--;
                    }
                }else{
                    if(row == col){
                        sum += mat[row][col];
                        if(i == j){
                            i++;
                            j--;
                        }
                    }
                    if(row == i && col == j && i != j){
                        sum += mat[row][col];
                         i++;
                         j--;
                    }
                }
            }
        }
        return sum;
    }
}