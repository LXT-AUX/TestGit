import java.util.List;

public class T139 {
    public static void main(String[] args) {
        String s = "leetcode";
        List<String> wordDict = List.of("leet","code");
        System.out.println(wordBreak(s,wordDict));
    }
    public static boolean wordBreak(String s, List<String> wordDict) {
        //创建dp数组
        boolean[] dp = new boolean[s.length()+1];//如果到字符串第i个字符结尾的子串能被wordDict组成，则为true
        //比方说woredict有个元素为a，那么dp[1]需要为true，此时也要求dp[1-1]也就是dp[0]为true
        dp[0] = true;
        for(int i = 1; i <= s.length(); i++){
            //遍历字典
            for(String word : wordDict){
                int n = word.length();
                if(i >= n && s.substring(i-n,i).equals(word)) {
                    if (dp[i - n]) {
                        dp[i] = true;
                        break;
                    }
                }
            }
        }
        return dp[s.length()];
    }
}
