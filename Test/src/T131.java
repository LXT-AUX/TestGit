import java.util.ArrayList;
import java.util.List;

public class T131 {
    public static void main(String[] args) {
        String s = "aab";
        partition(s);
    }
    public static List<List<String>> partition(String s) {
        //创建res
        List<List<String>> res = new ArrayList<>();
        //创建list
        List<String> list = new ArrayList<>();
        //调用回溯
        backtrack(s, 0, res, list);
        return res;

    }
    public static boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public static void backtrack(String s, int start, List<List<String>> res, List<String> list) {
        if (start == s.length()) {
            res.add(new ArrayList<>(list));
        }
        //start是要处理的数组下标，之所以是substring(start,i + 1),是因为该函数取左不取右
        //每次都保证加入res的是回文串，才进入下一次递归
        for (int i = start; i < s.length(); i++) {
            if (isPalindrome(s.substring(start, i + 1))) {
                list.add(s.substring(start, i + 1));
                backtrack(s, i + 1, res, list);
                list.removeLast();
            }
        }
    }
}
