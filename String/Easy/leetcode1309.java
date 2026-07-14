//https://leetcode.com/problems/decrypt-string-from-alphabet-to-integer-mapping/description/

class Solution {
    public String freqAlphabets(String s) {
        StringBuilder sb = new StringBuilder();
        int i = 0;

        while(i < s.length()){
            if(i+2 < s.length() && s.charAt(i+2) == '#'){
                int num = (s.charAt(i) - '0') * 10 + (s.charAt(i + 1) - '0');
                char ch = (char)('a' + num - 1);
                sb.append(ch);
                i += 3;
            }
            else{
                int num = s.charAt(i) - '0';
                char ch = (char)('a' + num - 1);
                sb.append(ch);
                i += 1;
            }
        }
        return sb.toString();
    }
}