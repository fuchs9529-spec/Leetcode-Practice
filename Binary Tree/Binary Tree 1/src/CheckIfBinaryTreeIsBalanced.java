public class CheckIfBinaryTreeIsBalanced {
    private int getHeight(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return Math.max(getHeight(root.left), getHeight(root.right)) + 1;
    }

    public boolean isBalanced(TreeNode root) {
        if (root == null) {
            return true;
        }
        boolean isleftB = isBalanced(root.left);
        boolean isRightB = isBalanced(root.right);
        if (!isleftB || !isRightB) {
            return false;
        }
        int leftHight = getHeight(root.left);
        int rightHight = getHeight(root.right);
        if (Math.abs(leftHight - rightHight) > 1) {
            return false;
        }
        return true;
        // Write your solution here
    }
}
