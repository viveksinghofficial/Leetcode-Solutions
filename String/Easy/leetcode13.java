// https://leetcode.com/problems/roman-to-integer/description/

class Solution {
    public int romanToInt(String s) {
      int sum = 0;
      int i = 0;
      while(i < s.length()){
        int current = value(s.charAt(i));

        if(i < s.length() - 1){
            int next = value(s.charAt(i+1));
            if(current < next){
                sum += next - current;
                i += 2;
            }
            else{
                sum += current;
                i++;
            }
        }
        else{
            sum += current;
            i++;
        }
      }
      return sum;
    }
    public int value(char ch) {
        switch (ch) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }
}