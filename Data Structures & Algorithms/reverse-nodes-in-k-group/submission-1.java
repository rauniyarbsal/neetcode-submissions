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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummyNode = new ListNode(0);
        dummyNode.next = head;
        ListNode groupPrev = dummyNode;

        while(true){

            ListNode kth = groupPrev;

            for(int i=0; i < k && kth != null; i++){
                kth = kth.next;

            }

            if(kth == null) break;

            ListNode groupNext = kth.next;
            ListNode groupHead = groupPrev.next;

            ListNode prev = groupNext;
            ListNode curr = groupHead;

            while(curr != groupNext){
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;

            }

            groupPrev.next = prev;
            groupPrev = groupHead;

        }

        return dummyNode.next;
    }
}
