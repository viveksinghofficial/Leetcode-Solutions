//https://leetcode.com/problems/remove-nth-node-from-end-of-list/description/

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
    ListNode* removeNthFromEnd(ListNode* head, int n) {
        if(head==NULL){
            return NULL;
        }
        ListNode* temp = head;
        int count=0;
        
        while(temp != NULL){
            temp = temp->next;
            count++;
        }
        int req = count-n;
        temp = head;
        if (req==0){
            return head->next;
        }
        while(--req){
            temp = temp->next;
        }
        if(temp->next != NULL){
            temp->next = temp->next->next;
        }
        return head;
    }
};