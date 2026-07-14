//https://leetcode.com/problems/next-greater-element-iii/description/

class Solution {
    public int nextGreaterElement(int n) {
        char[] digits = String.valueOf(n).toCharArray();
        int pivot = -1;
        
        //finding pivot
        for(int i = digits.length - 2; i >=0; i--){
            if(digits[i] < digits[i+1]){
                pivot = i;
                break;
            }
        }

        if(pivot == -1){
            return -1;
        }
        
        //find swap digit
        for(int j = digits.length - 1; j > pivot; j--){
            if(digits[j] > digits[pivot]){
                char temp = digits[j];
                digits[j] = digits[pivot];
                digits[pivot] = temp;
                break;
            }
        }
        //reverse the suffix
        int left = pivot + 1;
        int right = digits.length - 1;

        while (left < right) {
            char temp = digits[left];
            digits[left] = digits[right];
            digits[right] = temp;

            left++;
            right--;
        }

        long ans = Long.parseLong(new String(digits));
        if (ans > Integer.MAX_VALUE) {
            return -1;
        }
        return (int) ans;
    }
}