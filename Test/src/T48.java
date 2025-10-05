public class T48 {
    public static void main(String[] args) {
        int[][] matrix = {{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}};
        rotate2(matrix);
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

    }

    public static void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                swap(matrix, new int[]{i, j}, new int[]{i, n - 1 - j});
            }
        }
       for (int i = 0; i < n / 2; i++) {
            for (int j = 0; j < n - i; j++) {
                swap(matrix, new int[]{i, j}, new int[]{n - j - 1, n - i - 1});
            }
        }
        for (int j = 0; j < n / 2; j++) {
            for (int i = n / 2; i < n -j; i++) {
                swap(matrix, new int[]{i, j}, new int[]{n - j - 1, n - i - 1});
            }
        }
    }
    //把矩阵分成四大块，将一块里面的所有元素遍历交换完成就可以
    public static void rotate1(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n / 2; ++i) {
            for (int j = 0; j < (n + 1) / 2; ++j) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n - j - 1][i];
                matrix[n - j - 1][i] = matrix[n - i - 1][n - j - 1];
                matrix[n - i - 1][n - j - 1] = matrix[j][n - i - 1];
                matrix[j][n - i - 1] = temp;
            }
        }
    }
    //先旋转最外层，一次循环交换四个，再依次往内部走，注意二层循环j要跟着i变化
    public static void rotate2(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n / 2; ++i) {
            for (int j = i; j < n - 1 - i; ++j) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n - j - 1][i];
                matrix[n - j - 1][i] = matrix[n - i - 1][n - j - 1];
                matrix[n - i - 1][n - j - 1] = matrix[j][n - i - 1];
                matrix[j][n - i - 1] = temp;
            }
        }
    }

    public static void swap(int[][] matrix, int[] from, int[] to) {
        int temp = matrix[from[0]][from[1]];
        matrix[from[0]][from[1]] = matrix[to[0]][to[1]];
        matrix[to[0]][to[1]] = temp;
    }
}
