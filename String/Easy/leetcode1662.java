//https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/description/

class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        String s1 = "";
        String s2 = "";

        for(String st : word1){
            s1 = s1.concat(st);
        }

         for(String str : word2){
            s2 = s2.concat(str);
        }

        if(s1.equals(s2)){
            return true;
        }
        return false;
    }
}