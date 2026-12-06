public class MergeTwoSortedLinkedLists {
    public ListNode merge(ListNode one, ListNode two) {
        ListNode dummy=new ListNode(0);
        ListNode tail=dummy;
        while(one!=null&&two!=null) {
            if (one.value <= two.value) {
                tail.next = one;
                one = one.next;
            } else {
                tail.next = two;
                two = two.next;
            }
            tail = tail.next;// Write your solution here
        }

        if (one!=null) {
            tail.next=one;
        }else {
            tail.next = two;
        }
        return dummy.next;
    }
}
