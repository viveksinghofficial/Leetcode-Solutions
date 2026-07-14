//https://leetcode.com/problems/fair-candy-swap/description/

import java.util.HashSet;
class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int answer[] = new int[2];

        int sumA = 0;
        int sumB = 0;
        
        //calcualating total number of candies alice has
        for(int num : aliceSizes){
            sumA += num;
        }

        //calcualating total number of candies bob has
        for(int num : bobSizes){
            sumB += num;
        }

        //adding bob candies boxes in a hashset
        HashSet<Integer> bobC = new HashSet<>();
         for(int num : bobSizes){
            bobC.add(num);
        }

        //computing difference of candies that alice and bob will exchange
        int diff = (sumA - sumB)/2;
       
       //traversing alice boxes and computing needed box for each alice box
        for(int num : aliceSizes){
            int needed = num - diff;
            //find needed box in bob boxes
            if(bobC.contains(needed)){
                answer[0] = num;
                answer[1] = needed;
            }
        }
        return answer;
    }
}