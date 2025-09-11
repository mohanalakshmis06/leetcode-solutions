/*
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode *detectCycle(struct ListNode *head) {
   struct ListNode* slow=head;
   struct ListNode* fast=head;
   int flag=-1;
   while(fast && slow && fast->next)
   {
        slow=slow->next;
        fast=fast->next->next;
        if (slow==fast)
        {
            flag=0;
            break;
        }    
   }
   if (flag==-1)
   return NULL;
   else
   {slow=head;
   while(slow!=fast)
   {
        slow=slow->next;
        fast=fast->next;
   }
   return slow;
   }
}
