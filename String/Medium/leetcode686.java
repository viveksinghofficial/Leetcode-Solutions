//https://leetcode.com/problems/repeated-string-match/description/

class Solution {
    public int repeatedStringMatch(String a, String b) {
        int count = 1;
        String repeated = a;

        while(repeated.length() < b.length()){
            repeated += a;
            count++;
        }

        if(repeated.contains(b)){
            return count;
        }
        else{
            repeated += a;
            if(repeated.contains(b)){
                return count + 1;
            }
        }
        return -1;
    }
}