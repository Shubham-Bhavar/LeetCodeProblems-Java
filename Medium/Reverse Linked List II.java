
/*
 * Problem: 92. Reverse Linked List II
 *
 * Approach: One-Pass Iterative Reversal
 *
 * Steps:
 * 1. Create a dummy node before the head.
 * 2. Move prev to the node just before position left.
 * 3. Keep the first node of the sublist fixed.
 * 4. Repeatedly move the next node to the front
 *    of the sublist until position right is reached.
 * 5. Return dummy.next.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) {
 *         this.val = val;
 *         this.next = next;
 *     }
 * }
 */

class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        // Move to the node before left
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        ListNode curr = prev.next;

        // Reverse nodes between left and right
        for (int i = 0; i < right - left; i++) {

            ListNode nextNode = curr.next;

            curr.next = nextNode.next;
            nextNode.next = prev.next;
            prev.next = nextNode;
        }

        return dummy.next;
    }
}
