public class T5 {
    public static void main(String[] args) {
        System.out.println(longestPalindrome("babad"));
    }

    public static String longestPalindrome(String s) {
        //定义dp数组dp[i][j]表示s[i...j]是否是回文串
        boolean[][] dp = new boolean[s.length()][s.length()];
        //确定递推式，dp[i][j] = (s[i] == s[j]) && dp[i+1][j-1]//可以看出每一个
        //dp[i][j]都依赖于dp[i+1][j-1]，所以需要从下到上，从左到右遍历，即从左下方遍历，同时i小于j
        //初始化
        for (int i = 0; i < s.length(); i++) {
            //处理对角线元素权威true
            dp[i][i] = true;

        }
        //遍历dp数组，找到最长的回文子串
        //记录回文字符串长度
        int max = 0;
        //记录回文字符串的起始位置
        int start = 0;
        //记录回文字符串的结束位置
        int end = 0;
        //动态规划
        for (int i = s.length() - 1; i >= 0; i--) {
            for (int j = i + 1; j < s.length(); j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    //第一种或情况为只有两个元素情况，第二种情况为多余两个元素的情况
                    dp[i][j] = (j - i == 1 || dp[i + 1][j - 1]);
                    if (dp[i][j]) {
                        if (j - i + 1 > max) {
                            max = j - i + 1;
                            start = i;
                            end = j;
                        }
                    }
                }
            }
        }
        return s.substring(start, end + 1);
    }
}
