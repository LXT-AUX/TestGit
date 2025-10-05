import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class T17 {
    //创建map存储数字与键值
    static HashMap<Character, String> map = new HashMap<Character, String>();

    static {
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");
    }

    public static void main(String[] args) {
        String digits = "23";
        System.out.println(letterCombinations(digits));
    }

    public static List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        if (digits.isEmpty()) {
            return ans;
        }
        StringBuilder sb = new StringBuilder();
        dfs(ans, sb, 0, digits);
        return ans;
    }

    //参数说明：ans表示最终答案，sb表示当前字符串，index表示当前处理到digits的第几个数字，digits表示输入的数字
    public static void dfs(List<String> ans, StringBuilder sb, int index, String digits) {
        //当index等于digits的长度时，表示已经处理完所有数字，将当前字符串加入答案中
        if (index == digits.length()) {
            ans.add(sb.toString());
            return;
        }
        //得到map中的键值，通过index知道我现在正在处理第几个数字"23",index=0,则处理2
        String s = map.get(digits.charAt(index));
        //得到数字后，是不是这个数字对应的所有字母都需要遍历都有可能选择，j = 0表示选择第该数字对应的第一个字母，但是显然
        //我还得选择其他的数字，我还需要选择第二个，第三个，所以需要递归调用dfs，index+1表示处理下一个数字
        for (int j = 0; j < s.length(); j++) {
            sb.append(s.charAt(j));
            dfs(ans, sb, index + 1, digits);
            //此时我当上面的递归执行完毕后是不是代表我选择了当前字符的所有结果已添加成功了，但一个数字对应三个字母abc，我是不是还需要尝试选择b和c的所有组合
            //我用来储存临时结果的容器sb在本次循环中已经添加了a了，执行下一次循环选择j = 1时候就需要把a删除，不然我的sb中存的就是ab，再进来一次循环就是abc了，显然不对
            //这一步也就是回溯算法的核心，递归中的归，函数执行完这一组分支准备执行下一组分支时需要将本次分支的影响清零
            sb.deleteCharAt(sb.length() - 1);
        }
    }

}
