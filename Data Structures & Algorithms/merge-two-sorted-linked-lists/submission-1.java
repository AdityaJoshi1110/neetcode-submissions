/**
 * Definition for singly‑linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // Dummy node – its value does not matter.
        ListNode dummy = new ListNode(-1);
        // Tail always points to the last node of the merged part.
        ListNode tail = dummy;

        // Walk while BOTH lists still have nodes.
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                // Attach the node from list1
                tail.next = list1;
                // Advance in list1
                list1 = list1.next;
            } else {
                // Attach the node from list2
                tail.next = list2;
                // Advance in list2
                list2 = list2.next;
            }
            // Move tail forward – now points at the node we just attached
            tail = tail.next;
        }

        // Exactly one of the lists may still contain nodes.
        // Because it is already sorted we can link it directly.
        tail.next = (list1 != null) ? list1 : list2;

        // The real head starts after the dummy sentinel.
        return dummy.next;
    }
}