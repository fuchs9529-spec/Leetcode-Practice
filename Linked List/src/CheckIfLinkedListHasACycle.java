public class CheckIfLinkedListHasACycle {
    public:
    bool hasCycle(ListNode* head) {
        ListNode slow = slow.next;
        ListNode fast = fast.next.next;

        if (slow == fast) {
            return true;                               // 出口 2：相遇 → 有环
        }
    }
        return false;

    }

