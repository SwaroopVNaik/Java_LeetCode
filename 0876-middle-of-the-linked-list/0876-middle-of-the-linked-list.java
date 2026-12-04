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
    public ListNode middleNode(ListNode head) 
    {
        // if list is empty
        if(head == null)
        {
            return null;
        }

        ListNode currentHeadSlow = head;
        ListNode currentHeadFast = head; 

        while(currentHeadFast != null && currentHeadFast.next != null)
        {
            currentHeadSlow = currentHeadSlow.next;

            currentHeadFast = currentHeadFast.next.next;
        }

        return currentHeadSlow;
    }
}