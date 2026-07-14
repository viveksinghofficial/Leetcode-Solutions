//https://leetcode.com/problems/spiral-matrix/description/

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> spiral = new ArrayList<>();
        int m = matrix.length;
        int n = matrix[0].length;

        int top = 0;
        int bottom = m - 1;
        int left = 0;
        int right = n - 1;

        while(top <= bottom && left <= right){
            // left -> right
           for(int i=left; i<=right; i++){
             spiral.add(matrix[top][i]);
           }
           top++;

            // top -> bottom
           for(int i=top; i<=bottom; i++){
              spiral.add(matrix[i][right]);
           }
           right--;

            // right -> left
           if(top <= bottom){
            for(int i=right; i>=left; i--){
                spiral.add(matrix[bottom][i]);
            }
            bottom--;

            // bottom -> top
            if(left <= right){
                for(int i=bottom; i>=top; i--){
                    spiral.add(matrix[i][left]);
                }
                left++;
            }
          }
       }
       return spiral;
    }
}