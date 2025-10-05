import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class T491 {
    public static void main(String[] args) {
        T491 t = new T491();
        int[] nums = {4,6,7,7};
        System.out.println(t.findSubsequences(nums));
    }
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<Integer> list = new ArrayList<>();
        dfs(nums, 0, list);
        return res;
    }
    public void dfs(int[] nums, int index, List<Integer> list) {
        if(list.size() >= 2) {
            res.add(new ArrayList<>(list));
            if (index == nums.length) {
                return;
            }
        }
        // 用于记录当前层已经使用过的元素
        //因为nums的数据总共就在-100 到100，用数组当hash表
        boolean[] used = new boolean[201];
        for (int i = index; i < nums.length; i++) {
            //添加进来的数要比list最后一个数大于等于
            if ((!list.isEmpty() && nums[i] < list.get(list.size() - 1)) || used[nums[i] + 100]) {
                continue;
            }
            used[nums[i] + 100] = true;
            list.add(nums[i]);
            dfs(nums, i + 1, list);
            list.removeLast();
        }
    }
}
