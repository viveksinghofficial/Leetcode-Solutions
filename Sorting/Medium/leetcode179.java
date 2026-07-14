//https://leetcode.com/problems/largest-number/description/

class Solution {
    public String largestNumber(int[] nums) {
        String arr[] = new String[nums.length];

        for(int i = 0; i < arr.length; i++){
           arr[i] = String.valueOf(nums[i]);
        }

        Arrays.sort(arr, (a,b) -> {
            return (b+a).compareTo(a+b);
        });

        if(arr[0].equals("0")){
            return "0";
        } 

        String ans = "";
        for(String str : arr){
            ans = ans.concat(str);
        }
        return ans;
    }
}