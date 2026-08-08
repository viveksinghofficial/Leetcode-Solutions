//https://leetcode.com/problems/longest-nice-substring/description/

class Solution {
    public String longestNiceSubstring(String s) {
        if(s.length() < 2){
            return "";
        }
        Set<Character> set = new HashSet<>();

        for(char ch : s.toCharArray()){
            set.add(ch);
        }

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isLowerCase(ch)){
                 if (!set.contains(Character.toUpperCase(ch))) {
                    // Uppercase version is missing
                    String left = longestNiceSubstring(s.substring(0, i));
                    String right = longestNiceSubstring(s.substring(i + 1));

                    if(left.length() >= right.length()){
                        return left;
                    }
                    else{
                        return right;
                    }
                }
            }else{
                 if (!set.contains(Character.toLowerCase(ch))) {
                    // Lowercase version is missing
                    String left = longestNiceSubstring(s.substring(0, i));
                    String right = longestNiceSubstring(s.substring(i + 1));

                    if(left.length() >= right.length()){
                        return left;
                    }
                    else{
                        return right;
                    }
                }
            }
        }
        return s;
    }
}