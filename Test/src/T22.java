import java.util.ArrayList;
import java.util.List;

public class T22 {
    public static void main(String[] args) {
        int n = 3;
        System.out.println(generateParenthesis1(n));
    }
    public static List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<String>();
        dfs(n, new StringBuilder(), ans);
        return ans;
    }
    public static void dfs (int n, StringBuilder sb, List<String> ans) {
        if (sb.length() == 2 * n) {
            if (isValid(sb.toString())) {
                ans.add(sb.toString());
            }
        }
        if (sb.length() < 2 * n) {
            dfs(n, sb.append("("), ans);
            sb.deleteCharAt(sb.length() - 1);
            dfs(n, sb.append(")"), ans);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
    //判断括号是否合法
    public static boolean isValid(String s) {
        if (s.length() % 2 != 0) {
            return false;
        }
        int[] arr = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                arr[i] = 1;
            }
            if (s.charAt(i) == ')') {
                arr[i] = -1;
            }
        }
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sum < 0) {
                return false;
            }
        }
        return sum == 0;
    }
    static List<String> res = new ArrayList<>();
    public static List<String> generateParenthesis1(int n) {
        if(n <= 0){
            return res;
        }
        getParenthesis("",n,n);
        return res;
    }

    private static void getParenthesis(String str,int left, int right) {
        if(left == 0 && right == 0 ){
            res.add(str);
            return;
        }
        if(left == right){
            //剩余左右括号数相等，下一个只能用左括号
            getParenthesis(str+"(",left-1,right);
        }else if(left < right){
            //剩余左括号小于右括号，下一个可以用左括号也可以用右括号
            if(left > 0){
                getParenthesis(str+"(",left-1,right);
            }
            getParenthesis(str+")",left,right-1);
        }
    }
}
