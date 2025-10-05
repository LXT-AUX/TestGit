public class T1143 {
    public static void main(String[] args) {

    }
    public static int longestCommonSubsequence(String text1, String text2) {
        //判断二者字符串长度
        int m = text1.length();
        int n = text2.length();
        //dp数组表示字符串t1前m个字符(包括m)和字符串t2前n个字符的最长公共子序列
        int[][] dp = new int[m + 1][n + 1];
        //递推式dp[m][n] = dp[m-1][n-1] + 1 (text1.charAt(m-1) == text2.charAt(n-1))
        //dp[m][n] = max(dp[m-1][n],dp[m][n-1]) (text1.charAt(m-1) != text2.charAt(n-1))
        //分析可知dp[m][n]只与dp[m-1][n-1],dp[m-1][n],dp[m][n-1]有关，由左上方退出
        //因为text1前0个字符和字符串所有字符最长公共子序列长度都为0，同理对text2，所以无需初始化
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                }else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }
}
