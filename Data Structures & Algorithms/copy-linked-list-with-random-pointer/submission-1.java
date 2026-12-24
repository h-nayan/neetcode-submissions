/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        if (head == null) return null;
        
        Node curr = head;
        while (curr != null) {
            Node new_node = new Node(curr.val);
            new_node.next = curr.next;
            curr.next = new_node;
            curr = new_node.next;
        }

        curr = head;
        while (curr != null) {
            if (curr.random != null) {
                curr.next.random = curr.random.next;
            }
            curr = curr.next.next;
        }

        curr = head;
        Node new_head = head.next;
        Node new_curr = new_head;

        while (curr != null) {
            curr.next = new_curr.next;
            curr = curr.next;
            if (curr != null) {
                new_curr.next = curr.next;
                new_curr = new_curr.next;
            }
        }

        return new_head;
    }
}
