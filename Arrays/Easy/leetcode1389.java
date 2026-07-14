//https://leetcode.com/problems/create-target-array-in-the-given-order/description/

class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0; i<nums.length; i++){
            list.add(index[i], nums[i]);
        }

        int targetArray[] = new int[list.size()];
        for(int i=0; i<list.size(); i++){
            targetArray[i] = list.get(i);
        }
        return targetArray;
    }
}