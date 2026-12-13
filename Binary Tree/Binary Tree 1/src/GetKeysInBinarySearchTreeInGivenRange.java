import java.util.ArrayList;

public class GetKeysInBinarySearchTreeInGivenRange {
    public List<Integer> getRange(TreeNode root, int min, int max) {
        List<Integer> result = new ArrayList<>();
        input(root, min, max, result);
        return result;
    }

    public void input(TreeNode root, int min, int max, List<Integer> result) {
        if (root == null) {
            return;
        }
        if (root.key > min) {
            input(root.left, min, max, result);
        }
        if (root.key >= min && root.key <= max) {
            result.add(root.key);
        }
        if (root.key < max) {
            input(root.right, min, max, result);
        }// Write your solution here
    }
}