//https://leetcode.com/problems/reverse-nodes-in-k-group/description/

/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
    ListNode* reverseKGroup(ListNode* head, int k) {
        
        if(head==NULL){
            return NULL;
        }
        
        ListNode* prev = NULL;
        ListNode* curr = head;
        ListNode* forward = NULL;
        ListNode* check =  head;
        int count = 0;
        int nodecount=1;
        
        while(nodecount != k && check->next != NULL){
            check = check->next;
            nodecount++;
        }
        
        if(nodecount != k){
            return head;
        }
        else{
            while(curr != NULL && count<k){
            forward = curr->next;
            curr->next = prev;
            prev = curr;
            curr = forward;
            count++;
        }
      }
        
        if(forward != NULL){
            head->next = reverseKGroup(forward,k);
        }
        return prev;
    }
};