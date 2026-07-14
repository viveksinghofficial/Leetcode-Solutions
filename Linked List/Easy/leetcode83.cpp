//https://leetcode.com/problems/remove-duplicates-from-sorted-list/description/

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
    ListNode* deleteDuplicates(ListNode* head) {
        if(head==NULL){
            return NULL;
        }
        ListNode* curr = head;
        while(curr != NULL){
            if((curr->next != NULL) && curr->val == curr->next->val){
                ListNode* nexttonext = curr->next->next;
                ListNode* nodetodelete = curr->next;
                delete nodetodelete;
                curr->next = nexttonext;
            }
            else{
                curr = curr->next;
            }
        }
        return head;
    }
};