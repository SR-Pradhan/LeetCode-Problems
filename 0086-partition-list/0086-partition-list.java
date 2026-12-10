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

        ListNode lessDummy = new ListNode(0);
        ListNode largeDummy = new ListNode(0);

        ListNode lessTail = lessDummy;
        ListNode largeTail = largeDummy;

        ListNode curr = head;

        while(curr != null){

            ListNode temp = curr.next;

            if(curr.val < x){
                lessTail.next = curr;
                lessTail = lessTail.next;
            }else{
                largeTail.next = curr;
                largeTail = largeTail.next;
            }

            curr = temp;

        }

        largeTail.next = null;

        lessTail.next = largeDummy.next;

        return lessDummy.next;
    }
}