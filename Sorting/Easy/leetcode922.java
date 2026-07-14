//https://leetcode.com/problems/sort-array-by-parity-ii/description/

class Solution {
    public int[] sortArrayByParityII(int[] nums) {
      int i = 0;
      int j = 1;

        while (i < nums.length && j < nums.length) {

            if (nums[i] % 2 == 0) {
                i += 2;
            } else {

                while (nums[j] % 2 == 1) {
                    j += 2;
                }

                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;

                i += 2;
                j += 2;
            }
        }

        return nums;
    }
}