public class SearchInBST {
    public TreeNode search(TreeNode root, int key) {
        if (root == null || root.key == key) {
            return root;
        }
        if (root.key < key) {
            return search(root.right, key);
        } else {
            return search(root.left, key);
        }// Write your solution here
    }
}
