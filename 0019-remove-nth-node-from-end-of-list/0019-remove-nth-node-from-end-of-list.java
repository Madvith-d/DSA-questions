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
        if(head.next == null){
            return null;
        }
        int count = 1;
        ListNode cur = head;
        while(cur.next!=null){
            count++;
            cur = cur.next;
        }

        if(count == n){
            ListNode nex = head.next;
            head.next = null;
            return nex;
        }
        int temp=1;
        cur = head;
        while(temp!=(count-n) && cur.next != null){
            temp++;
            cur=cur.next;
        }
        ListNode del = cur.next;
        ListNode jn;
        if(del==null){
            jn=null;
        }else{
            jn=del.next;
            del.next = null;
        }
        cur.next = jn;
        
        return head;

    }
}