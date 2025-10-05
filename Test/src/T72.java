public class T72 {
    public static void main(String[] args) {

    }
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        //构建dp数组，dp[i][j]表示word1的前i个字符和word2的前j个字符的最小编辑距离,包含i，j本身，包含零状态所以要加1
        int[][] dp = new int[m+1][n+1];
        for (int i = 0; i <= m; i++) {
            //零个字符串就是空字符串，j为0只要删除word1中所有元素
            dp[i][0] = i;
        }
        for (int j = 0; j <= n; j++) {
            //零个字符串就是空字符串，i为0只要插入word2中所有元素(插入与删除等价)
            dp[0][j] = j;
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                //表示第i个字符和第j个字符相等，不需要操作，继承上一个状态
                if (word1.charAt(i-1) == word2.charAt(j-1)) {
                    dp[i][j] = dp[i-1][j-1];
                }else {
                    dp[i][j] = Math.min(Math.min(
                            dp[i - 1][j] + 1,//从word1中删除最后一个元素
                            dp[i][j - 1] + 1),//从word1中删除一个元素等价于从word2插入一个元素(操作次数相同)
                            dp[i - 1][j - 1] + 1);//替换word1中的最后一个元素)
                }
            }
        }
        return dp[m][n];
    }
}
