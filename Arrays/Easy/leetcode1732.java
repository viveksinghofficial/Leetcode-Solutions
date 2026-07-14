// https://leetcode.com/problems/find-the-highest-altitude/description/

class Solution {
    public int largestAltitude(int[] gain) {
        int Altitudes[] = new int[gain.length+1];
        Altitudes[0] = 0;

        for(int i=1; i<Altitudes.length; i++){
            Altitudes[i] = Altitudes[i-1] + gain[i-1];
        }

        int highest=Integer.MIN_VALUE;
        for(int j=0; j<Altitudes.length; j++){
            if(Altitudes[j] > highest){
                highest = Altitudes[j];
            }
        }
        return highest;
    }
}