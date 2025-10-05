import java.util.ArrayList;
import java.util.List;

public class T216 {
    //感觉换汤不换药,核心思想就是递归遍历所有情况
    //老规矩res保存答案
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> list = new ArrayList<>();
        dfs(k, n, 1, 0, list);
        return res;
    }

    public void dfs(int k, int n, int start, int sum, List<Integer> list) {
        if (sum > n || list.size() > k) {
            // 此时直接return
            return;
        }
        if (sum == n && list.size() == k) {
            // 将结果添加进答案
            res.add(new ArrayList<>(list));
            // 因为遍历后只会遍历比当前大的元素，在深入遍历不可能满足此情况
            return;
        }
        // 剪枝：如果剩余数字数量不足以构成 k 个元素的组合，就不再继续递归
        for (int i = start; i <= 9 - (k - list.size()) + 1; i++) {
            list.add(i);
            // 更新sum
            sum = sum + i;
            // 选了 i 元素进入下一层递归
            dfs(k, n, i + 1, sum, list);
            // 回溯
            list.remove(list.size() - 1);
            sum = sum - i;
        }
    }
}
