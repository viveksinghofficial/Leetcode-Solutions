// https://leetcode.com/problems/swap-adjacent-in-lr-string/description/

class Solution {
    public boolean canTransform(String start, String result) {
        int n = start.length();
        int i = 0, j = 0;

        while (i < n || j < n) {

            // Skip all X's in start
            while (i < n && start.charAt(i) == 'X') {
                i++;
            }

            // Skip all X's in result
            while (j < n && result.charAt(j) == 'X') {
                j++;
            }

            // If one pointer reaches the end, both must reach the end
            if (i == n || j == n) {
                return i == n && j == n;
            }

            // Non-X characters must match
            if (start.charAt(i) != result.charAt(j)) {
                return false;
            }

            // L can only move left
            if (start.charAt(i) == 'L' && i < j) {
                return false;
            }

            // R can only move right
            if (start.charAt(i) == 'R' && i > j) {
                return false;
            }

            i++;
            j++;
        }

        return true;
    }
}