// https://leetcode.com/problems/count-number-of-homogenous-substrings/description/

class Solution {
    public int countHomogenous(String s) {
       int count = 1;
       long ans = 1;

       for(int i = 0; i < s.length() - 1; i++){
          if(s.charAt(i) == s.charAt(i+1)){
            count++;
          }  
          else{
            count = 1;
          }
          ans += count;
       } 
       return (int)(ans % 1_00_000_0007);
    }
}