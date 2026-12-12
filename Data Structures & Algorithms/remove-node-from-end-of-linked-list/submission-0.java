/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 * [1 2 3 4] n = 2
 */

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummyNode = new ListNode();
        dummyNode.next = head;
        ListNode pOne = dummyNode;
        ListNode pTwo = dummyNode;
        for (int i = 0; i < n; i++) {
            pTwo = pTwo.next;
        }

        while (pTwo.next !=null) {
            pOne = pOne.next;
            pTwo = pTwo.next;
        }

        pOne.next = pOne.next.next;
        return dummyNode.next;


    }
}
