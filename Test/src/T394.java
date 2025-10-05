import java.util.Stack;

public class T394 {
    public static void main(String[] args) {
        String s = "3[a[c]]";
        System.out.println(decodeString1(s));
    }
    public static String decodeString(String s) {
        //遍历字符串入栈
        Stack<String> strStack = new Stack<>();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i++) {
           if (s.charAt(i) != ']') {
               strStack.push(s.charAt(i) + "");
           }else {
               //出栈
               StringBuilder temp = new StringBuilder();
               while(!strStack.isEmpty() && !strStack.peek().equals("[")) {
                   temp.append(strStack.pop());
               }
               //排出"["
               strStack.pop();
               //取出数字
               StringBuilder num = new StringBuilder();
               while(!strStack.isEmpty() && Character.isDigit(strStack.peek().charAt(0))) {
                   num.append(strStack.pop());
               }
               //将nums倒序
               num.reverse();
               //将nums转为数字
               int nums = Integer.parseInt(num.toString());
               //将temp重复nums次
               sb.append(String.valueOf(temp).repeat(Math.max(0, nums)));
               //将sb倒序并入栈
               sb.reverse();
               while(!sb.isEmpty()) {
                   strStack.push(sb.charAt(0) + "");
                   sb.deleteCharAt(0);
               }
           }
        }
        //将栈中剩余的字符串加入sb
        while(!strStack.isEmpty()) {
            sb.append(strStack.pop());
        }
        return sb.reverse().toString();
    }
    //标答
    public static String decodeString1(String s) {
        // 创建一个整数栈，用于存储数字
        Stack<Integer> numStack = new Stack<>();
        // 创建一个字符串栈，用于存储字符串
        Stack<StringBuilder> strStack = new Stack<>();
        // 创建一个StringBuilder对象，用于存储当前层的字符串
        StringBuilder currentStr = new StringBuilder();
        // 创建一个整数变量，用于存储当前数字
        int currentNum = 0;
        // 遍历字符串s
        for (char c : s.toCharArray()) {
            // 如果字符是数字
            if (Character.isDigit(c)) {
                // 将数字累加到currentNum中
                currentNum = currentNum * 10 + (c - '0');
            // 如果字符是'['
            } else if (c == '[') {
                // 将当前数字压入数字栈
                numStack.push(currentNum);
                // 将当前字符串压入字符串栈
                strStack.push(currentStr);
                // 重置当前层字符串
                currentStr = new StringBuilder();
                // 重置当前数字
                currentNum = 0;
            // 如果字符是']'
            } else if (c == ']') {
                // 从数字栈中弹出一个数字
                int repeat = numStack.pop();
                // 从字符串栈中弹出一个字符串
                StringBuilder temp = strStack.pop();
                // 将当前字符串重复repeat次，并拼接到temp中
                temp.append(currentStr.toString().repeat(repeat));
                // 更新当前层字符串
                currentStr = temp;
            // 如果字符是其他字符
            } else {
                // 将字符拼接到当前层字符串中
                currentStr.append(c);
            }
        }
        // 返回最终结果
        return currentStr.toString();
    }
}
