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
    public boolean isPalindrome(ListNode head) {
        
        if(head == null)
        {
            return false;
        }

        boolean isPalindrome = false;

        ListNode currentHead = head;

        int valuecount = 0;

        while(head != null)
        {
            valuecount = valuecount + 1;
            head = head.next;
        }

        int [] newArray = new int[valuecount];
        int newIndex = 0;

        while(currentHead != null)
        {
            newArray[newIndex ++] = currentHead.val;
            currentHead = currentHead.next;
        }

        int index = 0;
        int lastIndex = newArray.length - 1;

        while(index <= newArray.length && lastIndex >= 0)
        {
            if(newArray[index] == newArray[lastIndex])
            {
                isPalindrome = true;
            }
            else
            {
                isPalindrome = false;
                break;
            }

            index = index + 1;
            lastIndex = lastIndex - 1;
        }

        return isPalindrome;

    }
}
