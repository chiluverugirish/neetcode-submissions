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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode fast=head;
        int count=1;
        while(count<n){
            fast=fast.next;
            count++;
        }
        if(fast.next==null && n==1)return null;
        ListNode slow=head;
        ListNode prev=null;
        while(fast.next!=null){
            fast=fast.next;
            prev=slow;
            slow=slow.next;
        }
        if(slow==head)return head.next;
       
        prev.next=slow.next;
         slow.next=null;
        return head;
    }
}
