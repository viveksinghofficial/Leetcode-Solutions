//https://leetcode.com/problems/add-binary/description/

class Solution {
    public String addBinary(String a, String b) {
        StringBuilder sb = new StringBuilder();

        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        while(i >= 0 || j >= 0 || carry != 0){
            int bitA = 0;
            if(i >= 0){
                bitA = a.charAt(i) - '0';
            }else{
                bitA = 0;
            }
            
            int bitB = 0;
            if(j >= 0){
                bitB = b.charAt(j) - '0';
            }else{
                bitB = 0;
            }

            int sum = bitA + bitB + carry;
            sb.append(sum % 2);
            carry = sum / 2;

            i--;
            j--;
        }
        return sb.reverse().toString();
    }
}