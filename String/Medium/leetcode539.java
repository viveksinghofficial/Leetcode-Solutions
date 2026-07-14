// https://leetcode.com/problems/minimum-time-difference/description/

class Solution {
    public int findMinDifference(List<String> timePoints) {
       int minutesList[] = new int[timePoints.size()];
       int i = 0;

        for (String time : timePoints) {
            int hours = Integer.parseInt(time.substring(0, 2));
            int minutes = Integer.parseInt(time.substring(3, 5));
            minutesList[i] = hours * 60 + minutes;
            i++;
        }

        Arrays.sort(minutesList);
        int ans = Integer.MAX_VALUE;
        for(int j = 0; j < minutesList.length - 1; j++){
            int diff = minutesList[j+1] - minutesList[j];
            ans = Math.min(ans,diff);
        }
        
        int first = minutesList[0];
        int last = minutesList[minutesList.length - 1];
        ans = Math.min(ans, (first+1440) - last);

        return ans;
    }
}