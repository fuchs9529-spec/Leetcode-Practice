public class GenerateLinkedList {
    public class Solution {
        public ListNode generate(int n) {
            ListNode head = new ListNode(0);
            ListNode tail = head;
            for (int i = 1; i < n; i++) {
                tail.next = new ListNode(i);
                tail = tail.next;
            }
            return head;
        }
    }

}
