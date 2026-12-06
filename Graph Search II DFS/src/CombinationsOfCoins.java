import java.util.ArrayList;

public class CombinationsOfCoins {
    public List<List<Integer>> combinations(int target, int[] coins) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(target, coins, 0, new ArrayList<>(), result);
        return result;
    }

    private void dfs(int target, int[] coins, int index,
                     List<Integer> solution, List<List<Integer>> result) {
        if (index == coins.length) {
            if (target == 0) {
                result.add(new ArrayList<>(solution));   // 复制一份
            }
            return;                                       // 不管凑没凑成都要停
        }
        int max = target / coins[index];
        for (int i = 0; i <= max; i++) {
            solution.add(i);                                    // 吃：这种硬币用 i 个
            dfs(target - i * coins[index], coins, index + 1, solution, result);
            solution.remove(solution.size() - 1);               // 吐
        }
    }
}
