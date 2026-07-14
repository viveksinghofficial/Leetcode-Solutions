//https://leetcode.com/problems/majority-element-ii/description/

class Solution {
public:
    vector<int> majorityElement(vector<int>& nums) {
        int sz=nums.size();
        int num1=-1,num2=-1,count1=0,count2=0;
        for(int el : nums){
            if(el==num1){
                count1++;
            }
            else if(el==num2){
                count2++;
            }
            else if(count1==0){
                num1=el;
                count1=1;
            }
            else if(count2==0){
                num2=el;
                count2=1;
            }
            else{
                count1--;
                count2--;
            }
        }
        vector<int> ans;
        count1=count2=0;
        
        for(int i=0;i<sz;i++){
            if(nums[i]==num1){
                count1++;
            }
            else if(nums[i]==num2){
                count2++;
            }
        }
        if(count1>sz/3){
            ans.push_back(num1);
        }
        if(count2>sz/3){
            ans.push_back(num2);
        }
        return ans;
    }
};