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
public class CheckIfBinaryTreeIsCompleted {
    public boolean isCompleted(TreeNode root) {
        List<Integer> result= new ArrayList<>();
        if(root==null){
            return true;
        }
        Queue<TreeNode> queue= new ArrayDeque<>();
        boolean flag=false;
        queue.offer(root);
        while(!queue.isEmpty()){
            TreeNode cur=queue.poll();

            if(cur.left==null){
                flag=true;
            }else if(cur.left!=null&&flag==true){
                return false;
            }else{
                queue.offer(cur.left);
            }
            if(cur.right==null){
                flag=true;
            }else if(cur.right!=null&&flag==true){
                return false;
            }else{
                queue.offer(cur.right);
            }
        }
        return true;// Write your solution here
    }
}
