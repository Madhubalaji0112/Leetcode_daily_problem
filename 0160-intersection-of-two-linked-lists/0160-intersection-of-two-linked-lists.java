/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
// public class Solution {
//     public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
//         int lena = 0;
//         int lenb =0;

//         ListNode curra = headA;
//         ListNode currb = headB;

//         while(curra != null){
//             lena++;
//             curra = curra.next;
//         }

//         while(currb != null){
//             lenb++;
//             currb = currb.next;
//         }

//         curra = headA;
//         currb = headB;

//         while(lena > lenb){
//             curra = curra.next;
//             lena--;
//         }

//         while(lenb > lena){
//             currb = currb.next;
//             lenb--;
//         }

//         while(curra != currb){
//             curra = curra.next;
//             currb = currb.next;
//         }
//         return curra;
//     }
// }
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        ListNode curra = headA;
        ListNode currb = headB;

        while(curra != currb){
            if(curra == null) curra = headB;
            else curra = curra.next;

            if(currb == null) currb = headA;
            else currb = currb.next;
        }
        
        return curra;
    }
}