public class T279 {
    //动态规划法，先需要一步步迭代得到每个数所需要的完全平方数的最少数量
    //比方说我在处理数据i时，依次遍历1,4,9这些完全平方数，如果选1答案就转变成了i - 1需要的完全平方数最小数量再加上选的这个1
    //如果选4答案就转变成了i - 4需要的完全平方数最小数量再加上选的这个4，可能会有很多答案，我们动态存储这些答案最小值
    public int numSquares(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = i;
            for (int j = 1; j * j <= i; j++) {
                dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
            }
        }
        return dp[n];
    }
}
