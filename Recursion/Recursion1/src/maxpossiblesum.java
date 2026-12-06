public class maxpossiblesum {
    private int max = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        maxSumToLeaf(root);
        return max;
    }

    private int maxSumToLeaf(TreeNode node) {
        if (node.left == null && node.right == null) {
            return node.key;
        }
        if (node.left == null) {
            return node.key + maxSumToLeaf(node.right);
        }
        if (node.right == null) {
            return node.key + maxSumToLeaf(node.left);
        }
        int leftSum = maxSumToLeaf(node.left);
        int rightSum = maxSumToLeaf(node.right);
        max = Math.max(max, leftSum + node.key + rightSum);
        return node.key + Math.max(leftSum, rightSum);
    }
}
