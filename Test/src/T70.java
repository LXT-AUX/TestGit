import javax.xml.transform.Source;

public class T70 {
    public static void main(String[] args) {
        System.out.println(climbStairs(45));
    }

    public static int climbStairs(int n) {
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }
        int dp = 0;
        //表示前方第一个台阶
        int pre1 = 2;
        //表示前方第二个台阶
        int pre2 = 1;
        for (int i = 3; i <= n; i++) {
            dp = pre2 + pre1;
            pre2 = pre1;
            pre1 = dp;
        }
        return dp;
    }
    public int climbStairs1(int n) {
        int p = 0, q = 0, r = 1;
        for (int i = 1; i <= n; ++i) {
            p = q;
            q = r;
            r = p + q;
        }
        return r;
    }
}
