// https://leetcode.com/problems/reverse-prefix-of-word/description/

class Solution {
    public String reversePrefix(String word, char ch) {
        StringBuilder sb = new StringBuilder();

        int idx = word.indexOf(ch);
        while(idx >= 0){
            sb.append(word.charAt(idx));
            idx--;
        }

        int index = word.indexOf(ch);
        for(int i = index + 1; i < word.length(); i++){
            sb.append(word.charAt(i));
        }
        return sb.toString();
    }
}