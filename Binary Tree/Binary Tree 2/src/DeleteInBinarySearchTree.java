/*Delete the target key K in the given binary search tree if the binary search tree contains K. Return the root of the binary search tree.

Find your own way to delete the node from the binary search tree, after deletion the binary search tree's property should be maintained.

Assumptions

There are no duplicate keys in the binary search tree

The smallest larger node is first candidate after deletion

 */
public class DeleteInBinarySearchTree {
    public TreeNode deleteTree(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        if (root.key > key) {
            root.left = deleteTree(root.left, key);
            return root;
        }
        if (root.key < key) {
            root.right = deleteTree(root.right, key);
            return root;
        }
        //1.leaf&only right
        if (root.left == null) {
            return root.right;
        }
        if (root.right == null) {
            return root.left;
        }

        if (root.right.left == null) {
            root.right.left = root.left;
            return root.right;
        }
        TreeNode smallest = deleteSmall(root.right);
        smallest.left = root.left;
        smallest.right = root.right;

        return smallest;// Write your solution here
    }

    private TreeNode deleteSmall(TreeNode cur) {
        TreeNode prev = cur;
        cur = cur.left;
        while (cur.left != null) {
            prev = cur;
            cur = cur.left;
        }
        prev.left = cur.right;
        return cur;
    }
}
