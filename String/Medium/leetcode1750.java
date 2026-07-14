// https://leetcode.com/problems/minimum-length-of-string-after-deleting-similar-ends/description/

class Solution {
    public int minimumLength(String s) {
        int left = 0;
        int right = s.length() - 1;

        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                break;
            }

            char ch = s.charAt(left);

            while(left <= right && ch == s.charAt(left)){
                left++;
            }

            while(left <= right && ch == s.charAt(right)){
                right--;
            }
        }
        return right - left + 1;
    }
}