public class PreorderTraversalOfBinaryTree {
    public List<Integer> preOrder(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Traversal(root, result);
        return result;// Write your solution here
    }

    public void Traversal(TreeNode root, List<Integer> result) {
        if (root == null) {
            return;
        }
        result.add(root.key);
        Traversal(root.left, result);
        Traversal(root.right, result);

    }

}
