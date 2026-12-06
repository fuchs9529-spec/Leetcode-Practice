import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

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
public class PrintTreeinLevelOrder {
    public List<Integer> bfs(TreeNode root) {
        List<Integer> result= new ArrayList<>();
        if(root==null){
            return result;
        }
        Queue<TreeNode> queue=new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            TreeNode cur=queue.poll();
            result.add(cur.key);
            if(cur.left!=null){
                queue.offer(cur.left);
            }
            if(cur.right!=null){
                queue.offer(cur.right);
            }
        }
        return result;// Write your solution here
    }
}
