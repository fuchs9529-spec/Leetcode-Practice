public class LowestCommonAncestorI {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode one, TreeNode two) {
        if (root == null || root == one || root == two) {
            return root;
        }
        TreeNode left = lowestCommonAncestor(root.left, one, two);
        TreeNode right = lowestCommonAncestor(root.right, one, two);

        if (left != null && right != null) {
            return root;          // 一个在左、一个在右，当前节点就是 LCA
        }
        return left != null ? left : right;   // 都在同一边，把找到的往上传
    }
}
