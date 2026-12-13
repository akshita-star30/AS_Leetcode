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
    public ListNode partition(ListNode head, int x) {
        if(head == null){
            return null;
        }
        ListNode small = new ListNode(0);
        ListNode large = new ListNode(0);
        ListNode small2 = small;
        ListNode large2 = large;
        ListNode current = head;
        while(current != null){
            if(current.val < x){
                small2.next = current;
                small2 = small2.next;
            }
            else{
                large2.next = current;
                large2 = large2.next;
            }
            current = current.next;
        }
        small2.next = large.next;
        large2.next = null;
        head = small.next;
        return head;
    }
}