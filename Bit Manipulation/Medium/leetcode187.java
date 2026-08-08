//https://leetcode.com/problems/repeated-dna-sequences/description/

class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Map<String, Integer> map = new HashMap<>();

        int left = 0;
        int right = 10;

        while(right <= s.length()){
            String sequence = s.substring(left, right);

            map.put(sequence, map.getOrDefault(sequence, 0) + 1);

            left++;
            right++;
        }

        List<String> ans = new ArrayList<>();

        for(Map.Entry<String, Integer> entry : map.entrySet()){
            if(entry.getValue() > 1){
                ans.add(entry.getKey());
            }
        }
        return ans;
    }
}