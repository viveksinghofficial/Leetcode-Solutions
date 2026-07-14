//https://leetcode.com/problems/plus-one/description/

class Solution {
    public int[] plusOne(int[] digits) {
        
        // Traverse from last digit
        for(int i=digits.length - 1; i>=0; i--){
            if(digits[i] < 9){
                digits[i]++; //add 1
                return digits; // return answer
            }

            //if last digit is 9
            digits[i] = 0;
        }

        //if all digits were 9
        int result[] = new int[digits.length+1];
        result[0] = 1;
        return result;
    }
}