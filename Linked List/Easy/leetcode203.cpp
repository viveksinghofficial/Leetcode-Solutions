//https://leetcode.com/problems/remove-linked-list-elements/description/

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
private:
    void insertnode(ListNode* &newhead, ListNode* &newTail, int val){
        ListNode* temp = new ListNode(val);
        if(newhead==NULL){
            newhead = temp;
            newTail = temp;
        }
        else{
            newTail->next = temp;
            newTail = temp;
        }
    }
public:
    ListNode* removeElements(ListNode* head, int val) {
        if(head==NULL){
            return head;
        }
        ListNode* temp = head;
        ListNode* newhead=NULL;
        ListNode* newTail=NULL;
        
        while(temp != NULL){
            if(temp->val != val){
               insertnode(newhead,newTail,temp->val);
            }
           temp = temp->next;
        }
        return newhead;
    }
};