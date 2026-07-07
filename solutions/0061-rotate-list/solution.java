/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode deleteEnd(ListNode head)
    {
        ListNode temp=head;
        ListNode prev=null;
        while(temp.next!=null)
        {
            prev=temp;
            temp=temp.next;
        }
        prev.next=null;
        return temp;
    }
    public ListNode insertbeg(ListNode head,ListNode newnode)
    {
        newnode.next=head;
        head=newnode;
        return head;
    }
    public ListNode rotateRight(ListNode head, int k) {
        ListNode temp=head;
        if (head==null || head.next==null || k==0)
        return head;
        int n=1;//length of list
        while(temp.next!=null)
        {
            temp=temp.next;
            n++;
        }
        //System.out.println(n);
        for(int i=0;i<k%n;i++)
        {
            ListNode newnode=deleteEnd(head);
            head=insertbeg(head,newnode);
        }
        return head;
    }
}
