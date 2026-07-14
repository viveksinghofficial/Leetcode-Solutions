//https://leetcode.com/problems/intersection-of-two-arrays/description/

import java.util.HashSet;
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> lookup = new HashSet<>();
        HashSet<Integer> result = new HashSet<>();

        for(int num : nums1){
            lookup.add(num);
        }

        for(int num : nums2){
            if(lookup.contains(num)){
                result.add(num);
            }
        }

        int answer[] = new int[result.size()];
        int i=0;
        for(int num : result){
           answer[i] = num;
           i++;
        }
        return answer;
    }
}