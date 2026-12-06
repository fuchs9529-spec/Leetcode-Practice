
/*Reverse pairs of elements in a singly-linked list.

Examples

L = null, after reverse is null
L = 1 -> null, after reverse is 1 -> null
L = 1 -> 2 -> null, after reverse is 2 -> 1 -> null
L = 1 -> 2 -> 3 -> null, after reverse is 2 -> 1 -> 3 -> null
*/





public class ReverseLinkedListInPairs {
    public ListNode reverseInPairs(ListNode head) {
        //base case
        if(head==null||head.next==null){
            return head;
        }
        ListNode N2=head.next;
        ListNode N3=head.next.next;
        ListNode subhead=reverseInPairs(N3);
        head.next.next=head;
        head.next=subhead;
        return N2;

        // Write your solution here
    }
}
