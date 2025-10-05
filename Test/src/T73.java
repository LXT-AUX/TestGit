import java.util.ArrayList;

public class T73 {
    public static void main(String[] args) {

    }
    public void setZeroes(int[][] matrix) {
        ArrayList<int[]> location = new ArrayList<>();
        //遍历行
        for (int i = 0; i < matrix.length; i++) {
            //遍历列
            for (int j = 0; j < matrix[0].length; j++)
                if (matrix[i][j] == 0)
                    location.add(new int[] {i,j});
        }
        for (int[] ints : location) {
            for (int i = 0; i < matrix[0].length; i++) {
                matrix[ints[0]][i] = 0;
            }
            for (int i = 0; i < matrix.length; i++)
                matrix[i][ints[1]] = 0;
        }
    }
}
