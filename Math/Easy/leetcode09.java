//https://leetcode.com/problems/palindrome-number/description/

class Solution {
    public boolean isPalindrome(int x) {
        boolean result = true;
        String s = Integer.toString(x);
        int[] arr = new int[s.length()];

        for(int i=0; i<arr.length; i++){
            arr[i] = s.charAt(i) - '0';
        }

        int left = 0;
        int right = arr.length - 1;
        while(left < right){
            if(arr[left] != arr[right]){
                 result = false;
            }
            left++;
            right--;
        }
        return result;
    }
}