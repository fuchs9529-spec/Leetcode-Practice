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
public class CousinsInBinaryTree {
    public boolean isCousin(TreeNode root, int a, int b) {
        List<Integer> result=new ArrayList<>();
        if(root==null){
            return false;
        }
        Queue<TreeNode> queue=new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int size=queue.size();
            Boolean isAexisit=false;
            Boolean isBexisit=false;
            for(int i=0;i<size;i++) {
                TreeNode cur=queue.poll();
                if (cur.key == a) isAexisit = true;
                if (cur.key == b) isBexisit = true;
                if (cur.left != null && cur.right != null) {
                    if (cur.left.key == a && cur.right.key == b) {
                        return false;
                    }
                    if (cur.left.key == b && cur.right.key == a) {
                        return false;
                    }
                }
                    if (cur.left != null) {
                        queue.offer(cur.left);
                    }
                    if (cur.right != null) {
                        queue.offer(cur.right);
                    }



            }
            if (isAexisit == true && isBexisit == true) {
                return true;
            } else if(isAexisit == true || isBexisit == true){
                return false;
            }
        }
        return false;// Write your solution here
    }
}
