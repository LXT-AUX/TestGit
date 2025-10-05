import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class T90 {
    public static void main(String[] args) {
        int[] nums = {1,2,2};
        T90 t = new T90();
        System.out.println(t.subsetsWithDup(nums));
    }
    List<List<Integer>> res = new ArrayList<List<Integer>>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<Integer> list = new ArrayList<>();
        dfs(nums, 0, list);
        return res;
    }
    //dfs遍历所有子集
    //index表示当前遍历到第几个元素
    //list保存当前子集
    public void dfs(int[] nums, int index, List<Integer> list) {
        res.add(new ArrayList<>(list));
        for (int i = index; i < nums.length; i++) {
            if (i > index && nums[i] == nums[i - 1]) {
                continue;
            }
            list.add(nums[i]);
            dfs(nums, i + 1, list);
            list.removeLast();
        }
    }
}
