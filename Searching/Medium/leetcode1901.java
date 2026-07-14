//https://leetcode.com/problems/find-a-peak-element-ii/description/

class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int n = mat[0].length;

        int low = 0;
        int high = n - 1;

        while(low <= high){
            int mid = low + (high - low)/2;

            int row = findMaxRow(mat, mid);

            int left = -1;
            if(mid > 0){
                left = mat[row][mid-1];
            }

            int right = -1;
            if(mid < (n - 1)){
                right = mat[row][mid + 1];
            }

            if (mat[row][mid] > left && mat[row][mid] > right){
                 return new int[]{row, mid};
            }
            else if (left > mat[row][mid]){
                 high = mid - 1;
            }
            else{
                low = mid + 1;
            } 
        }
        return new int[]{-1, -1};
    }
    public int findMaxRow(int[][] mat, int col){
       int maxRow = 0;

       for(int row = 1; row < mat.length; row++){
        if(mat[row][col] > mat[maxRow][col]){
            maxRow = row;
            }
        }
        return maxRow;
    }
}