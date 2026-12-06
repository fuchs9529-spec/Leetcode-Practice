import java.util.ArrayList;
import java.util.List;

public class Nqueen {
    public List<List<Integer>> nqueens(int n) {
        List<List<Integer>> result = new ArrayList<>();
        int[] cols = new int[n];
        helper(cols, 0, n, result);
        return result;
    }

    private void helper(int[] cols, int row, int n, List<List<Integer>> result) {
        if (row == n) {
            List<Integer> solution = new ArrayList<>();
            for (int col : cols) {
                solution.add(col);
            }
            result.add(solution);
            return;
        }
        for (int col = 0; col < n; col++) {
            if (isValid(cols, row, col)) {
                cols[row] = col;
                helper(cols, row + 1, n, result);
            }
        }
    }

    private boolean isValid(int[] cols, int row, int col) {
        for (int i = 0; i < row; i++) {
            if (cols[i] == col) {
                return false;
            }
            if (Math.abs(cols[i] - col) == Math.abs(i - row)) {
                return false;
            }
        }
        return true;
    }
}
