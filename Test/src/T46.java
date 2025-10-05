import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class T46 {
    public static void main(String[] args) {
        int[] nums = {1,2,3};
        List<List<Integer>> res = permute(nums);
        System.out.println(res);

    }
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        dfs(res, list,nums, new boolean[nums.length]);
        return res;
    }
    public static void dfs(List<List<Integer>> res, List<Integer> list, int index, int n) {
        if (index == n) {
            res.add(new ArrayList<>(list));
            return;
        }
        for (int i = index; i < n; i++) {
            Collections.swap(list, index, i);
            dfs(res, list, index + 1, n);
            Collections.swap(list, index, i);
        }
    }
    public static void dfs(List<List<Integer>> res, List<Integer> list, int[] nums,boolean[] used) {
        if (list.size() == nums.length) {
            res.add(new ArrayList<>(list));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            list.add(nums[i]);
            used[i] = true;
            dfs(res, list, nums, used);
            used[i] = false;
            list.removeLast();
        }
    }
}
