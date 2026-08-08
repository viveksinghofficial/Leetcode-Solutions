//https://leetcode.com/problems/gray-code/description/

class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> result = new ArrayList<>();
        for(int i = 0; i <= (1 << n) - 1; i++){
            int gray = i ^ (i >> 1);
            result.add(gray);
        }
        return result;
    }
}