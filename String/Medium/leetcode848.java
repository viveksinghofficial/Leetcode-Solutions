// https://leetcode.com/problems/shifting-letters/description/

class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int runningShift = 0;
        char[] arr = s.toCharArray();

        for(int i = shifts.length - 1; i >= 0; i--){
            runningShift = (runningShift + shifts[i]) % 26;
            char newChar = (char)('a' + (s.charAt(i) - 'a' + runningShift) % 26);
            arr[i] = newChar;
        }
        return new String(arr);
    }
}