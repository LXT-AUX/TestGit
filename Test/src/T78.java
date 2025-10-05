import java.util.ArrayList;
import java.util.List;

public class T78 {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        System.out.println(subsets(nums));
    }
    //创建一个res保存结果
    static List<List<Integer>> res = new ArrayList<>();
    public static List<List<Integer>> subsets(int[] nums) {
        List<Integer> list = new ArrayList<>();
        dfs(nums, 0, list);
        return res;
    }
    //dfs遍历所有子集
    //index表示当前遍历到第几个元素
    //list保存当前子集
    public static void dfs(int[] nums, int index, List<Integer> list) {
        res.add(new ArrayList<>(list));
        for (int i = index; i < nums.length; i++) {
            list.add(nums[i]);
            dfs(nums, i + 1, list);
            list.removeLast();
        }
    }
}
