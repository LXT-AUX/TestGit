public class T96 {
    public static void main(String[] args) {
        T96 t = new T96();
        System.out.println(t.numTrees(3));
    }
    public int numTrees(int n) {
        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[0] = 1;
        dp[2] = 2;
        for (int i = 3; i < n + 1; i ++) {
            for (int j = 1; j <= i; j++) {
                dp[i] = dp[i] + dp[j - 1] * dp[i-j];
            }
        }
        return dp[n];
    }
}

