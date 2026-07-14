//https://leetcode.com/problems/add-to-array-form-of-integer/description/

class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        List<Integer> result = new ArrayList<>();
        int i = num.length - 1;

        while (i >= 0 || k > 0) {
            if (i >= 0) {
                k += num[i];  // add digit
                i--;
            }

            result.add(k % 10); // store last digit
            k = k / 10;         // carry
        }

        Collections.reverse(result); // reverse to correct order
        return result;
    }
}