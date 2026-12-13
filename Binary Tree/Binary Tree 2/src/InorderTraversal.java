import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class InorderTraversal {
    public List<Integer> inOrder(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode helper = root;
        while (helper != null || !stack.isEmpty()) {
            if (helper != null) {
                stack.offerFirst(helper);
                helper = helper.left;
            } else {
                TreeNode cur = stack.pollFirst();
                result.add(cur.key);
                helper = cur.right;
            }
        }
        return result;// Write your solution here
    }
}
