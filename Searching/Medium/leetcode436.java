//https://leetcode.com/problems/find-right-interval/description/

class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int starts[][] = new int[intervals.length][2];

        for(int i=0; i<intervals.length; i++){
            starts[i][0] = intervals[i][0];
            starts[i][1] = i;
        }

        Arrays.sort(starts, (a,b) -> a[0] - b[0]);

        int answer[] = new int[intervals.length];

        for(int i=0; i<intervals.length; i++){
            int target = intervals[i][1];

            int start = 0;
            int end = starts.length - 1;

            int idx = -1;

            while(start <= end){
                int mid = start + (end - start)/2;

                if(starts[mid][0] >= target){
                    idx = starts[mid][1];
                    end = mid - 1;
                }
                else{
                    start = mid + 1;
                }
            }
            answer[i] = idx;
        }
        return answer;
    }
}