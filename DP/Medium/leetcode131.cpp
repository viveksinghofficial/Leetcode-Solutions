//https://leetcode.com/problems/palindrome-partitioning/description/

class Solution {
public:
    vector<vector<string>> partition(string s) {
        vector<vector<string>> ans;
        vector<string> path;
        func(0,s,ans,path);
        return ans;
    }
    
    void func(int index, string s, vector<vector<string>> &ans, vector<string> &path){
        if(index==s.size()){
            ans.push_back(path);
            return;
        }
        for(int i=index;i<s.size();i++){
            if(ispalindrome(index,s,i)){
                path.push_back(s.substr(index,i-index+1));
                func(i+1,s,ans,path);
                path.pop_back();
            }
        }
    }
    
    bool ispalindrome(int start,string s, int end){
        while(start<=end){
            if(s[start++]!=s[end--]){
                return false;
            }
        }
        return true;
    }
};