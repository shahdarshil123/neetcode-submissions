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
        if(head == null || head.next == null){
            return head;
        }
        
        ListNode dummy = new ListNode();

        dummy.next = head;
        ListNode prev = head;
        ListNode curr = head.next;

        while(curr != null){
            ListNode nxt = curr.next;
            if(curr.val == prev.val){
                this.removeNode(curr, prev);
            }
            else{
                prev = curr;
            }
            curr = nxt;
        }
        return dummy.next;
    }

    public void removeNode(ListNode curr, ListNode prev){
        ListNode nxt = curr.next;
        curr.next = null;
        prev.next = nxt;
    }
}
