public class T240 {
    public static void main(String[] args) {

    }

    public static boolean searchMatrix1(int[][] matrix, int target) {
        boolean flag = false;
        for (int[] ints : matrix)
            if (ints[0] <= target && ints[ints.length - 1] >= target) {
                flag = binarySearch(ints, target);
                if (flag) return true;
            }
        return false;
    }

    private static boolean binarySearch(int[] ints, int target) {
        int left = 0, right = ints.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (ints[mid] == target) return true;
            else if (ints[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return false;
    }

    public boolean searchMatrix(int[][] matrix, int target) {
        for (int[] ints : matrix) {
            if (ints[0] <= target && ints[ints.length - 1] >= target) {
                for (int anInt : ints) {
                    if (anInt == target) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    //z字搜索
    public boolean searchMatrix2(int[][] matrix, int target) {
        int x = 0, y = matrix[0].length - 1;
        while (x < matrix.length && y >= 0) {
            if (matrix[x][y] == target) {
                return true;
            }else if (matrix[x][y] > target) {
                y--;

            }else x++;
        }
        return false;
    }
}
