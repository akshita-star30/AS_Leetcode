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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head == null){
            return null;
        }
        ListNode dummy = new ListNode(0);
        ListNode prev = dummy;
        dummy.next = head;
        for(int i = 1; i < left; i++){
            prev = prev.next;
        }
        ListNode curr = prev.next;
        for(int i = 0; i < right - left; i++){
            ListNode tomove = curr.next;
            curr.next = tomove.next;
            tomove.next = prev.next;
            prev.next = tomove;
        }
        head = dummy.next;
        return head;
    }
}