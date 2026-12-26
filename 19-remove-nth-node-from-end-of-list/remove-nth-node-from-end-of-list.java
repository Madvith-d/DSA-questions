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
        ListNode fst = head;
        ListNode slw = head;
        int i;
        for(i=0;i<n;i++){
            fst = fst.next;
        }

        if(fst == null){
            return head.next ;
        }

        while(fst.next!=null){
            fst = fst.next;
            slw = slw.next;
        }

        slw.next = slw.next.next;
        return head;

    }
}