//https://leetcode.com/problems/sort-integers-by-the-number-of-1-bits/description/

class Solution {
    public int[] sortByBits(int[] arr) {
        Integer nums[] = new Integer[arr.length];
        for(int i = 0; i < arr.length; i++){
            nums[i] = arr[i];
        }

        Arrays.sort(nums, (a,b) -> {
            if(Integer.bitCount(a) != Integer.bitCount(b)){
                return Integer.compare(Integer.bitCount(a), Integer.bitCount(b));
            }
            return Integer.compare(a, b);
        });

        for(int i = 0; i < nums.length; i++){
            arr[i] = nums[i];
        }
        return arr;
    }
}