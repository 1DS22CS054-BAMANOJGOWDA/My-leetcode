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
        ListNode smallerdummy = new ListNode(0);
        ListNode greaterdummy = new ListNode(0);
        ListNode greatertail = greaterdummy;
        ListNode smallertail = smallerdummy;
        ListNode current = head;
        while(current != null){
            if(current.val < x){
                smallertail.next = current;
                smallertail = smallertail.next;
            }else{
                greatertail.next = current;
                greatertail = greatertail.next;
            }
            current = current.next;
        }
        smallertail.next = greaterdummy.next;
        greatertail.next = null;
        return smallerdummy.next;
    }
}