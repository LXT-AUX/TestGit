public class T343 {
    public static void main(String[] args) {
        T343 t = new T343();
        System.out.println(t.integerBreak1(10));
    }
    public int integerBreak(int n) {
        if (n == 2) {
            return 1;
        }
        // dp[i] 表示 i 的最大化乘积
        int[] dp = new int[n + 1];
        dp[2] = 1;
        for (int i = 3; i <= n; i++) {
            for (int j = 2; j < i; j++) {
                // 状态转移方程
                dp[i] = Math.max(dp[i], Math.max(dp[i - j] * j, (i - j) * j));
            }
        }
        return dp[n];
    }
    public int integerBreak1(int n) {
        if (n == 2) {
            return 1;
        }
        // dp[i] 表示拆分 i + 1 的最大乘积
        int[] dp = new int[n];
        // 初始化 dp[1] 表示拆分 2 的最大乘积
        dp[1] = 1;
        for (int i = 2; i < n; i++) {
            for (int j = 1; j <= i; j++) {
                // 状态转移方程
                //当外层循环为i时候，实际上是拆i + 1,所以j可以取到i
                //当拆j时候另一项实际上是i + 1 - j
                dp[i] = Math.max(dp[i], Math.max(dp[i - j] * j, (i - j + 1) * j));
            }
        }
        return dp[n - 1];
    }
}
