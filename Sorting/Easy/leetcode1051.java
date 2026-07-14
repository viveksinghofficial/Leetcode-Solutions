//https://leetcode.com/problems/height-checker/description/

class Solution {
    public int heightChecker(int[] heights) {
        int expected[] = new int[heights.length];
        int i = 0;
        for(int height : heights){
            expected[i] = height;
            i++;
        }

        Arrays.sort(expected);
        int count = 0;
        for(int j = 0; j<expected.length; j++){
            if(expected[j] != heights[j]){
                count++;
            }
        }
        return count;
    }
}