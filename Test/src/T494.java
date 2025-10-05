public class T494 {
    public static void main(String[] args) {
        T494 t494 = new T494();
        int[] nums = {100};
        System.out.println(t494.findTargetSumWays1(nums, -200));
    }
    int count = 0;
    public int findTargetSumWays(int[] nums, int target) {
        /**
         * 假设选的正数和为i，负数和为j，则i-j=target，i+j=sum，则i=(target+sum)/2
         * 问题转化为从数组中选出和为i的子集个数
         */
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        if (sum < target || (sum + target) % 2 == 1) {
            return 0;
        }
        int i = (sum + target) / 2;
        dfs(nums, i, 0, 0);
        return count;
    }
    //递归法
    public void dfs(int[] nums, int target, int index, int sum) {
        if (sum == target ) {
            count++;
        }
        if (index == nums.length) {
            return;
        }
        for (int i = index; i < nums.length; i++) {
            sum += nums[i];
            dfs(nums, target, i + 1, sum);
            sum -= nums[i];
        }
    }
    //动态规划
    public static int findTargetSumWays1(int[] nums, int target) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        if (sum < target || (sum + target) % 2 == 1 || (sum + target) < 0) {
            return 0;
        }
        int i = (sum + target) / 2;
        //dp代表从表示从前 i 个元素中选取若干数，使得它们的和为 j 的组合数
        int[][] dp = new int[nums.length + 1][i + 1];
        dp[0][0] = 1;
        for (int j = 1; j <= nums.length; j++) {
            for (int k = 0; k <= i; k++) {
                if (k >= nums[j - 1]) {
                    dp[j][k] = dp[j - 1][k] + dp[j - 1][k - nums[j - 1]];
                }else {
                    dp[j][k] = dp[j - 1][k];
                }
            }
        }
        return dp[nums.length][i];
    }
}
