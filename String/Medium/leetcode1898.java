//https://leetcode.com/problems/maximum-number-of-removable-characters/description/

class Solution {
    public int maximumRemovals(String s, String p, int[] removable) {
       int ans = 0;

       int low = 0;
       int high = removable.length;

       while(low <= high){
            int mid = low + (high - low)/2;

            boolean removed[] = new boolean[s.length()];
            for (int i = 0; i < mid; i++) {
                removed[removable[i]] = true;
            }

            int i = 0;
            int j = 0;
            while(i < s.length()){
               if(removed[i] == true){
                 i++;
                 continue;
               }
               else if(j < p.length() && s.charAt(i) == p.charAt(j)){
                 j++;
               }
               i++;
            }
            
            if(j == p.length()){
                ans = mid;
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
       }
       return ans;
    }
}