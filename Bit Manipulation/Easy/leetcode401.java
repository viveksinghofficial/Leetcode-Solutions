//https://leetcode.com/problems/binary-watch/description/

class Solution {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> ans = new ArrayList<>();

        for(int hour = 0; hour < 12; hour++){
            for(int minutes = 0; minutes < 60; minutes++){
                int hourBitCount = Integer.bitCount(hour);
                int minutesBitCount = Integer.bitCount(minutes);

                if(hourBitCount + minutesBitCount == turnedOn){
                    ans.add(String.format("%d:%02d", hour, minutes));
                }
            }
        }
        return ans;
    }
}