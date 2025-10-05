public class T32 {
    public static void main(String[] args) {
        T32 solution = new T32();
        System.out.println(solution.longestValidParentheses("()(())"));

    }
    public int longestValidParentheses(String s) {
        int length = s.length();
        if (length == 0) return 0;
        // dp[i]表示第i个元素结尾的最长有效括号
        int[] dp = new int[length + 1];
        int maxAns = 0;
        // 初始化，显然dp[0] = 0, dp[1] = 0;
        dp[0] = 0;
        dp[1] = 0;
        // 开始考虑两个元素的dp推导
        for (int i = 1; i < length; i++) {
            if(s.charAt(i) =='(') {
                // 这种情况不可能和前面组成有效括号
                dp[i + 1] = 0 ;
            }else {
                // 这种情况判断上一个有限括号的前一个是不是左括号
                //序号i判断的是第i+1个元素的最长括号，如果前一个元素是左括号则保底有长度为2的括号，还需判断dp[i - 1]是否可以续上
                if (s.charAt(i - 1) == '(') dp[i + 1] = dp[i - 1] + 2;
                else if (i - dp[i] -1 >= 0 && s.charAt(i - dp[i] - 1) == '(') dp[i + 1] = dp[i] + 2 + (
                        i - dp[i] - 1 >= 0 ? dp[i - dp[i] - 1] : 0);
                else dp[i + 1] = 0;
            }
            maxAns = Math.max(maxAns, dp[i + 1]);
        }
        return maxAns;
    }
}

