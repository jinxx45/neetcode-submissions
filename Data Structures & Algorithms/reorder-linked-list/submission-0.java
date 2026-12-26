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
        //find midPoint
        ListNode fast = head;
        ListNode slow = head;
        while(fast!= null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        // now reverse
        ListNode curr = slow;
        ListNode prev = null;
        ListNode next = curr.next;
        while(curr!= null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next; 
        }
        //two pointers approach. curr is the head of second half
        ListNode first = head;
        ListNode second = prev;
        while(second != slow){
            ListNode temp = first.next;
            first.next = second;
            first = temp;
            ListNode temp2 = second.next;
            second.next = first;
            second = temp2;
        }
    }
}
