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
    public boolean isPalindrome(ListNode head) {
        if(head == null || head.next == null){
            return true;
        }
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode before = null;
        ListNode curr = slow;      
        while(curr != null){
            ListNode after = curr.next;
            curr.next = before;
            before = curr;
            curr = after;
        }
        ListNode l1 = head;
        ListNode l2 = before;
        while(l2 != null){
            if(l1.val == l2.val){
                l1 = l1.next;
                l2 = l2.next;
            }
            else{
                return false;
            }
        }
        return true;
    }
}