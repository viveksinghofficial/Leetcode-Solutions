// https://leetcode.com/problems/print-words-vertically/description/

class Solution {
    public List<String> printVertically(String s) {
        String words[] = s.split(" ");

        //find longest word length
        int maxLength = 0;
        for(int i = 0; i < words.length; i++){
            maxLength = Math.max(maxLength, words[i].length());
        }

        List<String> answer = new ArrayList<>();

        for(int col = 0; col < maxLength; col++){

            StringBuilder sb = new StringBuilder();

            //Trversing every word of words array
            for(String word : words){
                if(col < word.length()){
                    sb.append(word.charAt(col));
                }
                else{
                    sb.append(" ");
                }
            }
            
            // Remove trailing spaces
            while (sb.length() > 0 && sb.charAt(sb.length() - 1) == ' ') {
                sb.deleteCharAt(sb.length() - 1);
            }

            //adding answer
            answer.add(sb.toString());
        }
        return answer;
    }
}