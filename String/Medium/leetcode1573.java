// https://leetcode.com/problems/number-of-ways-to-split-a-string/description/

class Solution {
    public int numWays(String s) {
        long ways = 0;
        int totalOnes = 0;
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '1'){
                totalOnes++;
            }
        }

        if(totalOnes == 0){
            long cuts = s.length() - 1;
            return (int)((cuts * (cuts - 1) / 2) % 1_000_000_007);
        }

        if(totalOnes % 3 != 0){
            return 0;
        }
        else{
            int k = totalOnes / 3;
            List<Integer> ones = new ArrayList<>();
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == '1') {
                    ones.add(i);
                }
            }
            int posK = ones.get(k-1);
            int posKplus1 = ones.get(k);
            int pos2K = ones.get(2*k - 1);
            int pos2Kplus1 = ones.get(2*k);

            int gap1 = posKplus1 - posK;
            int gap2 = pos2Kplus1 - pos2K;

            ways = (long)gap1 * gap2;
        }
        return (int)(ways % 1_000_000_007);
    }
}