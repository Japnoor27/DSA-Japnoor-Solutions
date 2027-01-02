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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null) return null;
        ListNode temp=head;
        int len=1;
        while(temp.next!=null){
            len++;
            temp=temp.next;
        }
        k=k%len;
        temp.next=head;
        int jump=len-k;
        temp=temp.next;
        while(jump>1){
            temp=temp.next;
            jump--;
        }
        ListNode newhead=temp.next;
        temp.next=null;
        return newhead;
    }
}