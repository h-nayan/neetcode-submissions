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
    public void reorderList(ListNode head) {
        
        ListNode f = head, s = head;

        while (f != null && f.next != null) {
            s = s.next;
            f = f.next.next;
        }
        
        ListNode prev = null;
        ListNode curr = s.next;
        s.next = null;

        while (curr != null) {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }

        ListNode currh = head;
        curr = prev;
        while (curr != null) {
            ListNode temp1 = currh.next;
            ListNode temp2 = curr.next;
            currh.next = curr;
            curr.next = temp1;
            currh = temp1;
            curr = temp2;
        }
    }
}
