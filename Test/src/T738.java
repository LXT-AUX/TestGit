import java.util.ArrayList;

public class T738 {
    public static void main(String[] args) {
        int n = 232;
        T738 t = new T738();
        System.out.println(t.monotoneIncreasingDigits(n));
    }
    public int monotoneIncreasingDigits(int n) {
        // 将数字转换为字符数组
        char[] digits = String.valueOf(n).toCharArray();
        int len = digits.length;
        int flag = len;
        // 从右向左遍历，找到第一个不满足单调递增的位置
        for (int i = len - 1; i > 0; i--) {
            if (digits[i - 1] > digits[i]) {
                flag = i;
                digits[i - 1]--;
            }
        }
        // 将不满足单调递增位置之后的所有数字置为 9
        for (int i = flag; i < len; i++) {
            digits[i] = '9';
        }
        // 将字符数组转换为整数
        return Integer.parseInt(new String(digits));
    }
}
