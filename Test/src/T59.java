public class T59 {
    public static void main(String[] args) {

    }
    public static int[][] generateMatrix(int n) {
        int[][] res = new int[n][n];
        int left = 0;
        int right = n - 1;
        int count = 0;
        //总共循环n/2次
        for (int i = 0; i < n / 2; i++) {
            //遍历最上面的边
            for (int j = left; j < right; j++) {
                //注意是++count，先自增1再赋值
                res[left][j] = ++count;
            }
            //遍历最右边的边
            for (int j = left; j < right; j++) {
                res[j][right] = ++count;
            }
            //遍历最下面的边
            for (int j = right; j > left; j--) {
                res[right][j] = ++count;
            }
            //遍历最左边的边
            for (int j = right; j > left; j--) {
                res[j][left] = ++count;
            }
            //经过一次遍历后下一次循环的边少元素个数少2
            left++;
            right--;
        }
        //直接判断count有没有达到n*n，如果没达到，说明n为奇数，中间还剩一个元素
        if (count < n * n) {
            res[n / 2][n / 2] = ++count;
        }
        return res;
    }
}
