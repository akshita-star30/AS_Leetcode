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
    public ListNode swapPairs(ListNode head) {
        if(head == null){
            return null;
        }
        ListNode dummy = new ListNode(0);
        ListNode prev = dummy;
        dummy.next = head;
        ListNode first = prev.next;
        while(first != null && first.next != null){
            ListNode second = first.next;
            first.next = second.next;
            second.next = prev.next;
            prev.next = second;
            prev = first;
            first = first.next;
        }
        head = dummy.next;
        return head;
    }
}