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
        ListNode curr = head;
        StringBuilder sb = new StringBuilder();
        while(curr != null){
            sb.append(String.valueOf(curr.val));
            curr = curr.next;
        }
        char[] arr = sb.toString().toCharArray();
        int res = 0;
        // if(arr[arr.length-1] == '1') res=1;
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i] == '1'){
                res += (int) Math.pow(2,arr.length-1-i);
            }
        }
        return res;
    }
}