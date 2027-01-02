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
    public ListNode deleteDuplicates(ListNode head) {
        int[] freq=new int[201];
        ListNode temp=head;
        while(temp!=null){
            freq[temp.val+100]++;
            temp=temp.next;
        }
        ListNode dummy=new ListNode(0);
        ListNode l1=dummy;
        temp=head;
        while(temp!=null){
            if(freq[temp.val+100]==1){
                l1.next=new ListNode(temp.val);
                l1=l1.next;
            }
            temp=temp.next;
        }
        return dummy.next;
    }
}