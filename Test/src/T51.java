import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class T51 {
    public static void main(String[] args) {

    }
    public void backtrack(
            List<List<String>> solutions,  // 存储所有有效解的集合
            int[] queens,                  // queens[row] = col，记录第 row 行皇后所在的列
            int n,                         // 棋盘大小 N×N
            int row,                       // 当前处理的行（从 0 开始）
            Set<Integer> columns,          // 已被占用的列
            Set<Integer> diagonals1,       // 已被占用的主对角线（左上到右下，差为 row - col）
            Set<Integer> diagonals2         // 已被占用的副对角线（右上到左下，和为 row + col）
    ) {
        // 终止条件：已处理完所有行，生成一个有效解
        if (row == n) {
            List<String> board = generateBoard(queens, n);  // 将皇后位置转换为棋盘
            solutions.add(board);
            return;
        }

        // 遍历当前行的每一列，尝试放置皇后
        for (int i = 0; i < n; i++) {
            // 检查列冲突：当前列 i 是否已被占用
            if (columns.contains(i)) {
                continue;
            }

            // 计算主对角线标识（同一主对角线的 row - col 为定值）
            int diagonal1 = row - i;
            if (diagonals1.contains(diagonal1)) {
                continue;  // 主对角线冲突
            }

            // 计算副对角线标识（同一副对角线的 row + col 为定值）
            int diagonal2 = row + i;
            if (diagonals2.contains(diagonal2)) {
                continue;  // 副对角线冲突
            }

            // 无冲突，放置皇后到当前列 i
            queens[row] = i;

            // 记录占用的列和对角线
            columns.add(i);
            diagonals1.add(diagonal1);
            diagonals2.add(diagonal2);

            // 递归处理下一行
            backtrack(solutions, queens, n, row + 1, columns, diagonals1, diagonals2);

            // 回溯：撤销当前选择，恢复状态
            queens[row] = -1;          // 可省略，因为后续会被覆盖
            columns.remove(i);         // 移除当前列占用
            diagonals1.remove(diagonal1);  // 移除主对角线占用
            diagonals2.remove(diagonal2);  // 移除副对角线占用
        }
    }
    public List<String> generateBoard(int[] queens, int n) {
        List<String> board = new ArrayList<>();
        for (int i = 0; i < n; i++) {  // 遍历每一行
            char[] row = new char[n];
            Arrays.fill(row, '.');     // 初始化当前行为全 '.'
            row[queens[i]] = 'Q';      // 在皇后位置（列 queens[i]）标记 'Q'
            board.add(new String(row)); // 将字符数组转换为字符串
        }
        return board;
    }
}
