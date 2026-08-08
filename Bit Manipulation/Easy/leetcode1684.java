//https://leetcode.com/problems/count-the-number-of-consistent-strings/description/

class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        boolean[] allowedChars = new boolean[26];

        for (char ch : allowed.toCharArray()) {
            allowedChars[ch - 'a'] = true;
        }

        int ans = 0;
        for(String str : words){

            boolean isConsistent = true;

            for(char ch : str.toCharArray()){
                if(!allowedChars[ch - 'a']){
                    isConsistent = false;
                    break;
                }
            }
            if(isConsistent){
                ans++;
            }
        }
        return ans;
    }
}