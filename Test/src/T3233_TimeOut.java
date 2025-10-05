public class T3233_TimeOut {
    public static void main(String[] args) {
        System.out.println(nonSpecialCount(5630, 58673));
        //System.out.println("======================================");


    }
    public static int nonSpecialCount(int l, int r) {
        int res = 0;
        //遍历l-r的每一个数，判断是否是特殊数
        for (int i = l; i <= r; i++) {
            if (!isSpecial(i)) {
                res++;
            }
        }
        return res;
    }

    private static boolean isSpecial(int i) {
        if (i == 1 || i == 3 || (i % 2 == 0 && i != 4)) {
            // 如果i等于1、3，或者i是偶数且不等于4，则返回false
            return false;
        }
        int count = 0;
        // 定义一个计数器，用于记录i的因数个数
        double temp = Math.sqrt(i);
        // 计算i的平方根
        if (i % temp == 0 ){
            // 如果i能被其平方根整除，则计数器加1
            count++;
        }
        for (int j = 2; j < temp; j++) {
            // 从2开始循环，到i的平方根
            if (i % j == 0) {
                // 如果i能被j整除，则返回false
                return false;
            }
        }
        // 如果计数器等于1，则返回true
        return count == 1;
    }
}
