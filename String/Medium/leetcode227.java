// https://leetcode.com/problems/basic-calculator-ii/description/

class Solution {
    public int calculate(String s) {
        Stack<Integer> stack = new Stack<>();
        int num = 0;
        char sign = '+';

        for(int i = 0; i < s.length(); i++){
          if(Character.isDigit(s.charAt(i))){
            num = num * 10 + s.charAt(i) - '0';
          }

          if ((!Character.isDigit(s.charAt(i)) && s.charAt(i) != ' ')
              || i == s.length() - 1) {
              switch(sign){
                case '+':
                    stack.push(num);
                    break;
                case '-':
                    stack.push(-num);
                    break;
                case '*':
                    stack.push(stack.pop()*num);
                    break;
                case '/':
                    stack.push(stack.pop()/num);
                    break;
              }
              
              sign = s.charAt(i);
              num = 0;
            }
        }

        int ans = 0;
        while(!stack.isEmpty()){
            ans += stack.pop();
        }

        return ans;
    }
}