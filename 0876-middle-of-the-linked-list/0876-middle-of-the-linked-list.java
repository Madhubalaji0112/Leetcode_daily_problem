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
    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

        }
        return slow;

    }
}
// class Solution {
//     public ListNode middleNode(ListNode head) {
//         int length =0;
//         ListNode curr = head;
//         while(curr != null){
//             length++;
//             curr = curr.next;
//         }
//         int mid = (length/2);
//         curr = head;
//         while(mid>0){
//             curr = curr.next;
//             mid--;
//         }
//         return curr;

//     }
// }