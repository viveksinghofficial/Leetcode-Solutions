//https://leetcode.com/problems/intersection-of-two-arrays-ii/description/

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        
        //frequency of elements in nums1
        for(int num : nums1){
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        //traversing nums2
        ArrayList<Integer> result = new ArrayList<>();
        for(int num : nums2){
            if(frequencyMap.containsKey(num) && frequencyMap.get(num) > 0){
                result.add(num);
                frequencyMap.put(num, frequencyMap.get(num) - 1);
            }
        }

        int answer[] = new int[result.size()];
        int i = 0;
        for(int num : result){
            answer[i] = result.get(i);
            i++;
        }
      return answer;
    }
}