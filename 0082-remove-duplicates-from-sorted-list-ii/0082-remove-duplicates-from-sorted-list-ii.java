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
      Map <Integer,Integer> map=new TreeMap<>();
     ListNode temp=head;

     while(temp!=null){
map.put(temp.val,map.getOrDefault(temp.val,0)+1);
temp=temp.next;
     }
     ListNode dummy=new ListNode(-1);
     ListNode l1=dummy;
     for(int key:map.keySet()){
        if(map.get(key)==1){
            l1.next=new ListNode(key);
        l1=l1.next;
        }
     }
     return dummy.next;
    }
}