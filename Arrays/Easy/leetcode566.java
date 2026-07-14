//https://leetcode.com/problems/reshape-the-matrix/description/

class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;

        if(m*n != r*c){
            return mat;
        }

        int reshaped[][] = new int[r][c];
        int a = 0;
        int b = 0;
        for(int i=0; i<mat.length; i++){
            for(int j=0; j<mat[i].length; j++){
                reshaped[a][b] = mat[i][j];
                b++;

                if(b == c){
                    b = 0;
                    a++;
                }
            }
        }
        return reshaped;
    }
}