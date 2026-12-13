import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class PostorderTraversal {
    public List<Integer> postOrder(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        ArrayDeque<TreeNode> stack = new ArrayDeque<>();
        TreeNode pre = null;
        stack.offerFirst(root);
        while (!stack.isEmpty()) {
            TreeNode cur = stack.peekFirst();
            if (pre == null || cur == pre.left || cur == pre.right) {
                if (cur.left != null) {
                    stack.offerFirst(cur.left);
                } else if (cur.right != null) {
                    stack.offerFirst(cur.right);
                } else {
                    result.add(cur.key);
                    stack.pollFirst();
                }
            } else if (pre == cur.left) {
                if (cur.right != null) {
                    stack.offerFirst(cur.right);
                } else {
                    result.add(cur.key);
                    stack.pollFirst();
                }
            } else {
                result.add(cur.key);
                stack.pollFirst();
            }
            pre = cur;
        }
        return result;// Write your solution here
    }
}
