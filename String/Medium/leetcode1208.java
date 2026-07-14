// https://leetcode.com/problems/get-equal-substrings-within-budget/description/

class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        int costs[] = new int[s.length()];

        for(int i = 0; i < s.length(); i++){
            int cost = Math.abs(s.charAt(i) - t.charAt(i));
            costs[i] = cost;
        }

        int left = 0;
        int currentCost = 0;
        int ans = 0;

        for(int right = 0; right < costs.length; right++){
            currentCost += costs[right];

            while(currentCost > maxCost){
                currentCost -= costs[left];
                left++;
            }

            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }
}