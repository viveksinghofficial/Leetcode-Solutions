//https://leetcode.com/problems/assign-cookies/description/

class Solution {
    public int findContentChildren(int[] g, int[] s) {
       Arrays.sort(g);
       Arrays.sort(s);

       int children = 0;
       int greed = 0;
       int cookie = 0;

       while(greed < g.length && cookie < s.length){
         if(s[cookie] >= g[greed]){
            children++;
            greed++;
            cookie++;
         }
         else{
            cookie++;
         }
       }
       return children;
    }
}