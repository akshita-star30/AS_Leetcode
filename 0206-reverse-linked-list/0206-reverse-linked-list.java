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
    public ListNode reverseList(ListNode head) {
        if (head == null){
            return null;
        }
        ListNode temp = head;
        ListNode after = temp.next;
        ListNode before = null;
        while(temp != null){
            after = temp.next;
            temp.next = before;
            before = temp;
            temp = after;
        }
        head = before;
        return head;
    }
}