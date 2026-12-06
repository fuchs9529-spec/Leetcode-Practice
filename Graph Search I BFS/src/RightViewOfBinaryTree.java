import javax.swing.tree.TreeNode;
import java.util.ArrayList;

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
public class RightViewOfBinaryTree {
    public List<Integer> rightView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if(root==null){
            return result;
        }
        Queue<TreeNode> queue= new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i=0;i<size;i++){

                TreeNode cur=queue.poll();
                if(i==size-1){
                    result.add(cur.key);
                }
                if(cur.left!=null){
                    queue.offer(cur.left);
              }
                if(cur.right!=null){
                    queue.offer(cur.right);
                }
            }

        }
        return result;
        }// Write your solutio\
}
