//https://leetcode.com/problems/combination-sum/description/

class Solution {
    public:
    void findcombinationsum(int ind, vector<int> &arr, int target, vector<vector<int>> &ans, vector<int> &ds){
        if(ind==arr.size()){
            if(target==0){
                ans.push_back(ds);
            }
            return;
        }
        //pick condition
        if(arr[ind]<=target){
            ds.push_back(arr[ind]);
            findcombinationsum(ind,arr,target-arr[ind],ans,ds);
            ds.pop_back();
        }
        // not pick condition
        findcombinationsum(ind+1,arr,target,ans,ds);
    }
    public:
    vector<vector<int>> combinationSum(vector<int>& candidates, int target) {
        vector<vector<int>> ans;
        vector<int> ds;
        findcombinationsum(0,candidates,target,ans,ds);
        return ans;
    }
};