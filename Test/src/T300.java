import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class T300 {
    public static void main(String[] args) {
        //生成测试数组
        int[] nums = {10, 9, 2, 5, 3, 4};
        //数组转化成list
        List<Integer> list = new ArrayList<>();
        for (int num : nums) {
            list.add(num);
        }
        //调用方法
        System.out.println(lengthOfLIS1(nums));
    }

    public static int lengthOfLIS(int[] nums) {
        //创建一个数组表示到第[i]位的最长递增子序列长度
        int[] dp = new int[nums.length];
        //将dp数组初始化为1
        Arrays.fill(dp, 1);
        //遍历nums
        for (int i = 1; i < nums.length; i++) {
            //遍历num[i]之前的元素
            for (int j = 0; j < i; j++) {
                //如果nums[i]>nums[j]，则更新dp[i]
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }
        //返回dp数组中的最大值
        return Arrays.stream(dp).max().getAsInt();
    }
    public static int lengthOfLIS1(int[] nums) {
        List<Integer> g = new ArrayList<>();
        for (int x : nums) {
            int j = binarySearch(g, x);
            if (j == g.size()) {
                g.add(x); // >=x 的 g[j] 不存在
            } else {
                g.set(j, x);
            }
        }
        return g.size();
    }

    // 开区间写法
    private static int lowerBound(List<Integer> g, int target) {
        int left = -1, right = g.size(); // 开区间 (left, right)
        while (left + 1 < right) { // 区间不为空
            // 循环不变量：
            // nums[left] < target
            // nums[right] >= target
            int mid = left + (right - left) / 2;
            if (g.get(mid) < target) {
                left = mid; // 范围缩小到 (mid, right)
            } else {
                right = mid; // 范围缩小到 (left, mid)
            }
        }
        return right; // 或者 left+1
    }
    //写一个利用二分法查找第一个大于等于target的方法
    public static int binarySearch(List<Integer> g, int target) {
        int left = 0;
        int right = g.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // 防止整数溢出的写法
            if (g.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
}
