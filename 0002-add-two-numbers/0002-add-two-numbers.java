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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode result = null;
        ListNode last = null;
        ListNode a = l1;
        ListNode b = l2;
        int carry = 0;
        while(a != null || b != null || carry > 0){
            int total = carry;
            if(a != null){
                total += a.val;
                a = a.next;
            }
            if(b != null){
                total += b.val;
                b = b.next;
            }
            int digit = total % 10;
            carry = total / 10;
            if(result == null){
                result = new ListNode(digit);
                last = result;
            }
            else{
                last.next = new ListNode(digit);
                last = last.next;
            }
        }
        return result;
    }
}