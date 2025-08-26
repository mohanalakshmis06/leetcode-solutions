/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode *detectCycle(struct ListNode *head) {
    struct ListNode* slow=head;
    struct ListNode* fast=head;
    int count=0;
    while((slow && fast)&&(fast->next))
    {
        slow=slow->next;
        fast=fast->next->next;
        count++;
        if (slow==fast)
        {
            break;
        }
    }
    if((slow!=fast)||(count==0))
    return NULL;
    slow=head;
    while(slow!=fast)
    {
        slow=slow->next;
        fast=fast->next;
    }
    return slow;
}
