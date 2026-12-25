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
        if(head == null || head.next == null) return head; 
        ListNode prev = head;
        ListNode curr = head.next;
        
        while(curr != null){
            int max = Math.max(prev.val,curr.val);
            int gcd = 0;
            for(int i =1;i<=max;i++){
                if(prev.val%i == 0 && curr.val%i == 0){
                    gcd = Math.max(gcd,i);
                } 
            }
            prev.next = new ListNode(gcd);
            prev.next.next = curr;
            prev = curr;
            curr = curr.next;
        }
        return head;

    }
}