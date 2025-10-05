import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class T322 {
    //回溯法
    //记录所有结果次数，但是超出内存限制了
    static List<Integer> res = new ArrayList<>();

    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        int amount = 11;
        System.out.println(coinChange2(coins, amount));
    }

    public static int coinChange(int[] coins, int amount) {
        if (amount == 0) {
            return 0;
        }
        dfs(coins, amount, 0, 0);
        return res.isEmpty() ? -1 : Collections.min(res);
    }

    public static void dfs(int[] coins, int amount, int index, int count) {
        if (amount == 0) {
            res.add(count);
        }
        if (amount < 0) {
            return;
        }
        //index取0代表可以重复选
        for (int i = index; i < coins.length; i++) {
            dfs(coins, amount - coins[i], 0, count + 1);
        }
    }
    //动态规划
    public static int coinChange2(int[] coins, int amount) {
        if (amount <= 0) {
            return -1;
        }
        //dp表示金额为i时所需要的最少组合，从0开始
        int[] dp = new int[amount + 1];
        for (int i = 0; i <= amount; i++) {
            //初始化赋值
            dp[i] = -1;
            for (int j = 0; j < coins.length; j++) {
                //这部分代码也是初始化赋值
                if (i == coins[j]) {
                    dp[i] = 1;
                    break;
                }
                if (i - coins[j] >= 0 && dp[i - coins[j]] != -1) {
                    dp[i] = dp[i] == -1 ? dp[i - coins[j]] + 1 : Math.min(dp[i], dp[i - coins[j]] + 1);
                }
            }
        }
        return dp[amount];
    }
}
