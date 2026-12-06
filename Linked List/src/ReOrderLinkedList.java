public class ReOrderLinkedList {
    public ListNode reorder(ListNode head) {
        if(head==null||head.next==null){
            return head;
        }
        ListNode mid=findmiddle(head);
        ListNode one=head;
        ListNode two=mid.next;
        mid.next=null;
        return merge(one,reverse(two));
    }
    public ListNode findmiddle(ListNode head){

        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null&&fast.next.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public ListNode reverse(ListNode head){
        ListNode cur=head;
        ListNode pre=null;
        while(cur!=null){
            ListNode next=cur.next;
            cur.next=pre;
            pre=cur;
            cur=next;
        }
        return pre;

    }
    public ListNode merge(ListNode one,ListNode two){
        ListNode dummy=new ListNode(0);
        ListNode cur=dummy;
        while(one!=null&&two!=null){
            cur.next=one;
            one=one.next;
            cur.next.next=two;
            two=two.next;
            cur=cur.next.next;

        }
        if(one!=null){
            cur.next=one;
        }
        if(two!=null){
            cur.next=two;
        }
        return dummy.next;

    }
}
