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
    public int getDecimalValue(ListNode head) {
        if(head == null){
            return 0;
        }
        ListNode current = head;
        int sum = 0;
        while(current != null){
            if(current.val == 1){
                sum = 2*sum + 1;
            }
            else{
                sum = 2*sum;
            }
            current = current.next;
        }
        return sum;
    }
}