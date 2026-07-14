//https://leetcode.com/problems/determine-if-string-halves-are-alike/description/

class Solution {
    public boolean halvesAreAlike(String s) {
        int count = 0;
        int mid = s.length() / 2;
        String vowel = "aeiouAEIOU";

        for(int i = 0; i < mid; i++){
            if(vowel.indexOf(s.charAt(i)) != -1){
                count++;
            }
            if(vowel.indexOf(s.charAt(i+mid)) != -1){
                count--;
            }
        }
        return count == 0;
    }
}