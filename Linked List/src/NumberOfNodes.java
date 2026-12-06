/**
 * class ListNode {
 *   public int value;
 *   public ListNode next;
 *   public ListNode(int value) {
 *     this.value = value;
 *     next = null;
 *   }
 * }
 */
public class NumberOfNodes {
    public int numberOfNodes(ListNode head) {
        // Write your solution here
        int count =0 ;
        ListNode cur =head;
        while(cur != null){
            count ++;
            cur = cur.next;
        }
        return count;
    }
}
