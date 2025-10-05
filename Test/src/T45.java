public class T45 {
    public static void main(String[] args) {
        int [] nums = {2,3,1,1,4};
        System.out.println(jump2(nums));
    }
    //动态规划
    public int jump(int[] nums) {
        int[] dp = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            dp[i] = Integer.MAX_VALUE;
        }
        dp[0] = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j <= i + nums[i] && j < nums.length; j++) {
                if (i - 1 > 0 && j < i - 1 + nums[i - 1]) {
                    continue;
                }
                dp[j] = Math.min(dp[j], dp[i] + 1);
            }
        }
        return dp[nums.length - 1];
    }
    //贪心算法正向
    public static int jump1(int[] nums) {
        int maxPosition = 0;
        int step = 0;
        int end = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            maxPosition = Math.max(maxPosition, i + nums[i]);
            //如果在某一次跳跃后计算到下一次跳跃maxPosition已经可以到达末尾了，提前结束循环，返回step + 1
            if (maxPosition >= nums.length - 1) {
                return step + 1;
            }
            //代表上一步跳跃还没超过n-1，需要继续跳跃
            if (i == end) {
                step++;
                end = maxPosition;
            }
        }
        return step;
    }
    //贪心算法反向
    public static int jump2(int[] nums) {
        int position = nums.length - 1;
        int step = 0;
        while (position > 0) {
            for (int i = 0; i < position; i++) {
                if (i + nums[i] >= position) {
                    position = i;
                    step++;
                    break;
                }
            }
        }
        return step;
    }
}
