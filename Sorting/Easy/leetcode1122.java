//https://leetcode.com/problems/relative-sort-array/description/

class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
       Map<Integer, Integer> freq = new HashMap<>();

       for(int num : arr1){
          freq.put(num, freq.getOrDefault(num, 0) + 1);
       }

       int ans[] = new int[arr1.length];
       int i = 0;
       for(int num : arr2){
         while(freq.get(num) > 0){
            ans[i] = num;
            i++;
            freq.put(num, freq.get(num) - 1);
         }
       }

       Arrays.sort(arr1);
       for(int num : arr1){
        while(freq.get(num) > 0){
            ans[i] = num;
            i++;
            freq.put(num, freq.get(num) - 1);
        }
       }
       return ans;
    }
}