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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        if(head == null) return head; 
        ListNode prev = head;
        ListNode curr = head.next;
        
        while(curr != null){
            int gcd = gcd(prev.val,curr.val);
            prev.next = new ListNode(gcd);
            prev.next.next = curr;
            prev = curr;
            curr = curr.next;
        }
        return head;

    }
    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}