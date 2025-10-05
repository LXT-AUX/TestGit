import java.util.ArrayList;
import java.util.List;

public class T54 {
    public static void main(String[] args) {
        //创建一个二维数组
        int[][] matrix = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(spiralOrder(matrix));


    }
    public static List<Integer> spiralOrder(int[][] matrix) {
        //创建一个list储存结果
        List<Integer> res = new ArrayList<>();
        //创建一个等大的数组表示是否遍历过
        boolean[][] visited = new boolean[matrix.length][matrix[0].length];
        //定义四个方向分别为右，下，左，上
        int[][] directions = {{0,1},{1,0},{0,-1},{-1,0}};
        int directionIndex = 0;
        int row = 0, col = 0;
        for (int i = 0; i < matrix.length * matrix[0].length; i++) {
            //如果下一个元素是否遍历过遍历过，则换方向
            if (visited[row][col]) {
                //回退运动
                row -= directions[directionIndex][0];
                col -= directions[directionIndex][1];
                directionIndex = (directionIndex + 1) % 4;
                //并且执行下一步运动
                row += directions[directionIndex][0];
                col += directions[directionIndex][1];
            }
            //判断是否越界，如果越界则修改方向
            if ((col >= matrix[0].length - 1 && directionIndex == 0) || (row >= matrix.length - 1 && directionIndex == 1)
                    || (col == 0 && directionIndex == 2) || (row == 0 && directionIndex == 3)) {
                directionIndex = (directionIndex + 1) % 4;
            }
            res.add(matrix[row][col]);
            visited[row][col] = true;
            //计算下一次运动的位置
            row += directions[directionIndex][0];
            col += directions[directionIndex][1];
        }
        return res;
    }
}
