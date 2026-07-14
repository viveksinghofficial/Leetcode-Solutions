// https://leetcode.com/problems/reverse-words-in-a-string-iii/description/

class Solution {
    public String reverseWords(String s) {
        StringBuilder ans = new StringBuilder();
        String[] words = s.split(" ");
        
        for(String str : words){
            StringBuilder sb = new StringBuilder(str).reverse();
            ans.append(sb + " ");
        }
        return ans.toString().trim();
    }
}