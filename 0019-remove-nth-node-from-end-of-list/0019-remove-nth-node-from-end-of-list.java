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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode curr = head;
        int length = 1;
        while(curr != null){
            curr = curr.next;
            length++;
        }
        int pos = length - n;
        curr = head;
        if(head == null) return null;
        if(pos == 1){
            head = head.next; return head;
        }
        length=1;
        while(length<pos-1){
            curr = curr.next;
            length++;
        }
        if(curr != null && curr.next != null){
            curr.next = curr.next.next;
        }
        return head;
    }
}