//https://leetcode.com/problems/shuffle-string/description/

class Solution {
    public String restoreString(String s, int[] indices) {
      char[] ans = new char[s.length()];

      for(int i = 0; i < ans.length; i++){
        ans[indices[i]] = s.charAt(i);
      }
      return new String(ans);
    }
}