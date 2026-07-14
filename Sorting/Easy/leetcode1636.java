// https://leetcode.com/problems/sort-array-by-increasing-frequency/description/

class Solution {
    public int[] frequencySort(int[] nums) {
        int ans[] = new int[nums.length];
        Map<Integer, Integer> map = new HashMap<>();
        
        //counting ferequency of each element in hasmap
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        //converting int to Integer object
        Integer[] arr = new Integer[nums.length];

        for (int i = 0; i < nums.length; i++) {
            arr[i] = nums[i];
        }

        //custom comparator
        Arrays.sort(arr, (a,b) -> {
            if(map.get(a) != map.get(b)){
                return map.get(a) - map.get(b);
            }
            return b - a;
        });

        //copying arr(Integer) into nums(int);
        for (int i = 0; i < nums.length; i++) {
            nums[i] = arr[i];
        }
        return nums;
    }
}