//https://leetcode.com/problems/multiply-strings/description/

class Solution {
    public String multiply(String num1, String num2) {
     int[] result = new int[num1.length() + num2.length()];

   for (int i = num1.length() - 1; i >= 0; i--) {
     int n1 = num1.charAt(i) - '0'; 
    for (int j = num2.length() - 1; j >= 0; j--) {
        // multiply digits
        int n2 = num2.charAt(j) - '0';
        int mul = n1 * n2;

        int sum = mul + result[i+j+1];

        // add to result[i + j + 1]
        result[i+j+1] = sum % 10;
        // carry goes to result[i + j]
        result[i+j] += sum / 10;
        }
    }
    StringBuilder sb = new StringBuilder();
    int i = 0;
    while (i < result.length && result[i] == 0) {
        i++;
    }

    while (i < result.length) {
        sb.append(result[i]);
        i++;
    }
    return sb.length() == 0 ? "0" : sb.toString();
    }
}