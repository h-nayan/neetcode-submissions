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
    public ListNode reverseList(ListNode head) {
        Deque<Integer> stk = new ArrayDeque<>();


        for (ListNode curr = head; curr != null; curr = curr.next) {
            stk.push(curr.val);
        }

        for (ListNode curr = head; curr != null; curr = curr.next) {
            curr.val = stk.pop();
        }

        return head;
    }
}
