public class T377 {
    public static void main(String[] args) {
        T377 t = new T377();
        int[] nums = {1,2,3};
        System.out.println(t.combinationSum3(nums, 4));
    }
    public int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;
        for (int i = 0; i < nums.length; i++) {
            for (int j = nums[i]; j < target + 1; j++) {
                dp[j] = dp[j] + dp[j - nums[i]];
            }
        }
        return dp[target];
    }
    public int combinationSum3(int[] nums, int target) {
        // 创建一个长度为 target + 1 的动态规划数组
        int[] dp = new int[target + 1];
        // 当目标值为 0 时，只有一种组合方式，即不选任何元素
        dp[0] = 1;

        // 外层循环遍历目标值
        for (int i = 1; i <= target; i++) {
            // 内层循环遍历数组中的每个元素
            for (int num : nums) {
                if (i - num >= 0) {
                    // 更新 dp[i] 的值
                    dp[i] += dp[i - num];
                }
            }
        }

        // 返回目标值为 target 时的组合数量
        return dp[target];
    }
}
