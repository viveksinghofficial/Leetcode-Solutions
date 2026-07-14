//https://leetcode.com/problems/find-in-mountain-array/description/

/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int length = mountainArr.length();
        int peak = peakIndexInMountainArray(mountainArr, length);
        int firstTry = orderAgnosticBS(target, mountainArr, 0, peak, true);
        if(firstTry != -1){
            return firstTry;
        }
        return orderAgnosticBS(target, mountainArr, peak+1, length-1, false);
    }
    public int peakIndexInMountainArray(MountainArray mountainArr, int length){
        int start = 0;
        int end = length-1;

        while(start < end){
            int mid = start + (end-start)/2;
                if(mountainArr.get(mid) > mountainArr.get(mid+1)){
                    end = mid;
                }else{
                    start = mid+1;
                }
        }
        return start;
    }

    public int orderAgnosticBS(int target, MountainArray mountainArr, int start, int end, boolean isAsc){
        while(start <= end){
            int mid = start + (end-start)/2;

            int midVal = mountainArr.get(mid);
            if(midVal == target){
                return mid;
            }

            if(isAsc){
                if(target < midVal){
                    end = mid - 1;
                }else{
                    start = mid +1;
                }
            }else{
                if(target < midVal){
                    start = mid + 1;
                }else{
                    end = mid - 1;
                }
            }
       }
       return -1;
    }
}