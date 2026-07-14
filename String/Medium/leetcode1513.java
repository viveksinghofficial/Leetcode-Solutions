// https://leetcode.com/problems/number-of-substrings-with-only-1s/description/

class Solution {
    public int numSub(String s) {
      int count = 0;
      long ans = 0;

      for(int i = 0; i < s.length(); i++){
        if(s.charAt(i) == '1'){
            count++;
            ans += count;
        }
        else{
            count = 0;
        }
      }
      return (int)(ans % 1_00_000_0007);
    }
}