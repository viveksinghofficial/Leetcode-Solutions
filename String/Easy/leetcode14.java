// https://leetcode.com/problems/longest-common-prefix/description/

class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder();

        int i = 0;
        while(i < strs[0].length()){
            for(int j = 1; j < strs.length; j++){
                if(i >= strs[j].length() || strs[0].charAt(i) != strs[j].charAt(i)){
                    return sb.length() == 0 ? "" : sb.toString();
                }
            }
            sb.append(strs[0].charAt(i));
            i++;
        }
        return sb.toString();
    }
}