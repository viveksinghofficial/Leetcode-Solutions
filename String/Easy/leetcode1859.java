//https://leetcode.com/problems/sorting-the-sentence/description/

class Solution {
    public String sortSentence(String s) {
        String arr[] = s.split(" ");

        Arrays.sort(arr, (a, b) ->
            Character.compare(
                a.charAt(a.length() - 1),
                b.charAt(b.length() - 1)
            )
        );

        StringBuilder sb = new StringBuilder();

        for (String str : arr) {
            sb.append(str.substring(0, str.length() - 1)).append(" ");
        }

        return sb.toString().trim();
    }
}