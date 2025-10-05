import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class T47 {
    // 用于存储最终所有不重复的全排列结果
    List<List<Integer>> res = new ArrayList<>();

    /**
     * 主方法，用于生成数组的所有不重复全排列
     * @param nums 输入的整数数组
     * @return 包含所有不重复全排列的列表
     */
    public List<List<Integer>> permuteUnique(int[] nums) {
        // 创建一个动态数组 list，将输入数组 nums 的元素添加进去
        List<Integer> list = new ArrayList<>();
        // 遍历输入数组 nums
        for (int num : nums) {
            // 将数组中的元素逐个添加到 list 中
            list.add(num);
        }
        // 调用深度优先搜索方法 dfs，从索引 0 开始生成全排列
        dfs(0, list);
        // 返回存储所有全排列结果的列表
        return res;
    }

    /**
     * 深度优先搜索方法，用于递归生成全排列
     * @param index 当前正在确定元素的索引位置
     * @param list 存储当前排列的列表
     */
    public void dfs(int index, List<Integer> list) {
        // 当 index 等于列表的大小时，说明已经生成了一个完整的排列
        if (index == list.size()) {
            // 将当前排列添加到结果列表 res 中，注意这里要使用 new ArrayList(list) 复制一份，避免后续修改影响结果
            res.add(new ArrayList<>(list));
            return;
        }
        // 用于标记在当前 index 位置已经使用过的元素，假设元素值范围在 [-10, 10]，因此数组长度为 21
        boolean[] used = new boolean[21];
        // 从 index 位置开始，尝试将不同的元素放到 index 位置
        for (int i = index; i < list.size(); i++) {
            // 如果当前元素已经在当前 index 位置使用过，跳过该元素，避免生成重复排列
            if (used[list.get(i) + 10]) {
                continue;
            }
            // 将 index 位置和 i 位置的元素交换，让 index 位置尝试不同的元素
            Collections.swap(list, index, i);
            // 标记当前放到 index 位置的元素已使用，因为i位置已经被交换到了index位置
            used[list.get(index) + 10] = true;
            // 递归调用 dfs 方法，处理下一个位置（index + 1）的元素
            dfs(index + 1, list);
            // 回溯操作，将之前交换的元素换回来，恢复到交换前的状态，以便尝试其他可能的排列
            Collections.swap(list, index, i);
        }
    }
}
