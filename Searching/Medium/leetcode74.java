//https://leetcode.com/problems/search-a-2d-matrix/description/

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[0].length - 1;
        boolean result = false;

        while(row < matrix.length && col >= 0){
            if(matrix[row][col] == target){
                result = true;
            }
            if(matrix[row][col] < target){
                row++;
            }
            else{
                col--;
            }
        }
        return result;
    }
}