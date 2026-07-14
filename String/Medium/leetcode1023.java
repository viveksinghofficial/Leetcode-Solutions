// https://leetcode.com/problems/camelcase-matching/

class Solution {
    public List<Boolean> camelMatch(String[] queries, String pattern) {
        List<Boolean> answer = new ArrayList<>();

        for(int i = 0; i < queries.length; i++){

            boolean valid = true;
            int j = 0;
            int k = 0;

            while(j < queries[i].length() && k < pattern.length()){
                char ch = queries[i].charAt(j);

                if(ch == pattern.charAt(k)){
                    j++;
                    k++;
                }
                else{
                    if(Character.isLowerCase(ch)){
                        j++;
                    }
                    else{
                        valid = false;
                        break;
                    }
                }
            }

            while(j < queries[i].length()){
                if(Character.isUpperCase(queries[i].charAt(j))){
                    valid = false;
                    break;
                }
                else{
                    j++;
                }
            }

            answer.add(valid && k == pattern.length());
        }
        return answer;
    }
}