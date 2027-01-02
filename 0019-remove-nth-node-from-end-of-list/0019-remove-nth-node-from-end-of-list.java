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
        int len=0;
        int cnt=0;
        ListNode temp=head;
        while(temp!=null){
            len++;
            temp=temp.next;
        }
        if(len==n) return head.next;
        int rem=len-n;
        temp=head;
        while(temp!=null){
            cnt++;
            if(cnt==rem && temp.next!=null){
temp.next=temp.next.next;
            }
            temp=temp.next;
        }
return head;
    }
}