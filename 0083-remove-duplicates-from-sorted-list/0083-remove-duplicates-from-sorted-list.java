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
    public ListNode deleteDuplicates(ListNode head) 
    {
        if(head == null)
        {
            return null;
        }

        ListNode result = head;
        ListNode currentHead = head.next; 

        while(currentHead != null)
        {
            if(head.val == currentHead.val)
            {
                currentHead = currentHead.next;
            }
            else
            {
                head.next = currentHead;
                head = head.next;
                currentHead = currentHead.next;
            }
        }

        head.next = null;

        return result;
    }
}