public class T3233 {
    public static void main(String[] args) {
        System.out.println(nonSpecialCount(1, 20));

    }
    /**如果是特殊数字，则一定只能是某一个质数的平方项，所以我们
     * 只需要统计在根号r范围内总共有多少个质数即可
     **/

    public static int nonSpecialCount(int l, int r) {
        int n = (int) Math.sqrt(r);
        int[] prime = new int[n + 1];
        int res = r - l + 1;
        for (int i = 2; i <= n; i++) {
            if (prime[i] == 0) {
                if (i * i <= r && i * i >= l) {
                    res--;
                }
                for (int j = i * i; j <= n; j += i) {
                    prime[j] = 1;
                }
            }
        }
        return res;
    }
}
