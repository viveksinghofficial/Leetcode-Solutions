//https://leetcode.com/problems/flipping-an-image/description/

class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int result[][] = new int[image.length][image[0].length];
        for(int i=0; i<image.length; i++){
            int n=0;
            for(int j=image[i].length-1; j>=0; j--){
                result[i][n++] = image[i][j]^1;
            }
        }
        return result;
    }
}