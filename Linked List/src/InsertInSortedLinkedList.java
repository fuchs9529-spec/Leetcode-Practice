public class InsertInSortedLinkedList {
    public ListNode insert(ListNode head, int value) {
        ListNode node =new ListNode(value);
        if(head==null||value<=head.value){
            node.next=head;
            return node;
        }

        ListNode prev=head;
        while(prev.next!=null&&prev.next.value<value){
            prev=prev.next;
        }
        node.next=prev.next;
        prev.next=node;
        return head;// Write your solution here
    }

}
