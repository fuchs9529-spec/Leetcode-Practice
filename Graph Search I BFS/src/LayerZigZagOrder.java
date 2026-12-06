import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

/**
 * public class TreeNode {
 *   public int key;
 *   public TreeNode left;
 *   public TreeNode right;
 *   public TreeNode(int key) {
 *     this.key = key;
 *   }
 * }
 */
public class LayerZigZagOrder {
    public List<Integer> zigZag(TreeNode root) {
        List<Integer> list =new ArrayList<>();
        if(root==null){
            return list;
        }
        Deque<TreeNode> deque =new ArrayDeque<>();
        deque.offer(root);
        int layer=0;
        while(!deque.isEmpty()){
            int size=deque.size();
            for(int i=0;i<size;i++) {
                if(layer%2==0) {
                    TreeNode tmp = deque.pollLast();
                    list.add(tmp.key);
                    if (tmp.right != null) {
                        deque.offerFirst(tmp.right);
                    }
                    if (tmp.left != null) {
                        deque.offerFirst(tmp.left);
                    }
                }
                else {
                    TreeNode tmp = deque.pollFirst();
                    list.add(tmp.key);
                    if(tmp.left!=null){
                        deque.offerLast(tmp.left);
                    }
                    if (tmp.right!=null) {
                        deque.offerLast(tmp.right);
                    }
                }


            }
            layer++;
        }
        return list;// Write your solution here
    }
}
