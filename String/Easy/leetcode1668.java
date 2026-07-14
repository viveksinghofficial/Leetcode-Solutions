// https://leetcode.com/problems/maximum-repeating-substring/description/

class Solution {
    public int maxRepeating(String sequence, String word) {
       String repeated = word;
       int k = 0;

       while(sequence.contains(repeated)){
         k++;
         repeated += word;
       }
       return k;
    }
}