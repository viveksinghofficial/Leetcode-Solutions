//https://leetcode.com/problems/check-if-n-and-its-double-exist/description/

class Solution {
    public boolean checkIfExist(int[] arr) {
        boolean result = false;

        for(int i=0; i<arr.length; i++){
            for(int j = 0; j<arr.length; j++){
                if(i != j && j < arr.length && arr[i] == 2 * arr[j]){
                    result = true;
                }
            }
        }
        return result;
    }
}