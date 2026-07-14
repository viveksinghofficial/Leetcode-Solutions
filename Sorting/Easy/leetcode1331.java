//https://leetcode.com/problems/rank-transform-of-an-array/description/

class Solution {
    public int[] arrayRankTransform(int[] arr) {
      int temp[] = new int[arr.length];

      int i = 0;

      for(int num : arr){
        temp[i] = num;
        i++;
      }

      Arrays.sort(temp);
      Map<Integer, Integer> map = new HashMap<>();
      int rank = 1;

      for(int num : temp){
        if(!map.containsKey(num)){
            map.put(num, rank);
            rank++;
        }
      }

      for(int j = 0; j < arr.length; j++){
        if(map.containsKey(arr[j])){
            arr[j] = map.get(arr[j]);
        }
      }
      return arr;
    }
}