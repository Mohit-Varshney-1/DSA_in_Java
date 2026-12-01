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
    public ListNode swapNodes(ListNode head, int k) {

        ListNode first = head;
        ListNode second = head;

        // Find kth node from beginning
        for(int i = 1; i < k; i++) {
            first = first.next;
        }

        // Keep reference to kth node
        ListNode temp = first;

        // Find kth node from end
        while(first.next != null) {
            first = first.next;
            second = second.next;
        }

        // Swap values
        int value = temp.val;
        temp.val = second.val;
        second.val = value;

        return head;
    }
}
