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

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        while (head != null) {

            ListNode next = head.next;

            if (next != null && head.val == next.val) {

                while (next != null && head.val == next.val) {
                    next = next.next;
                }

                prev.next = next;
                head = next;

            } else {
                prev = head;
                head = next;
            }
        }

        return dummy.next;
    }
}
