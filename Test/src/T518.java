public class T518 {
    public static void main(String[] args) {
        T518 t = new T518();
        int[] coins = {1, 2, 5};
        System.out.println(t.change(5, coins));
    }
    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        for (int i = 0; i < coins.length; i++) {
            int coin = coins[i];
            for (int j = coin; j <= amount; j++) {
                dp[j] = Math.max(dp[j], dp[j - coin] + 1);
            }
        }
        return dp[amount];
    }
}
