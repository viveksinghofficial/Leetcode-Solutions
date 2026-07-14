//https://leetcode.com/problems/sentence-similarity-iii/description/

class Solution {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {
        String arr1[] = sentence1.split(" ");
        String arr2[] = sentence2.split(" ");

        int leftMatches = 0;
        int rightMatches = 0;

        if(arr1.length > arr2.length){
            String temp[] = arr1;
            arr1 = arr2;
            arr2 = temp;
        }

        //counting of matching prefix of shorter array
        int left = 0;
        while(left < arr1.length && arr1[left].equals(arr2[left])) {
            left++;
        }

        //counting of matching suffix of shorter array
        int right = 0;
        while(right < arr1.length - left && 
            arr1[arr1.length - 1 - right].equals(arr2[arr2.length - 1 - right])){
            right++;
        }
        return left + right == arr1.length;
        }
}