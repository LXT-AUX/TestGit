import java.util.ArrayList;
import java.util.List;

public class NQueens {
    private int n;
    private int count;
    private List<List<String>> solutions;

    public List<List<String>> solveNQueens(int n) {
        this.n = n;
        this.count = 0;
        this.solutions = new ArrayList<>();
        dfs(0, 0, 0, 0, new ArrayList<>());
        return solutions;
    }

    private void dfs(int row, int col, int diag1, int diag2, List<String> path) {
        if (row == n) {
            solutions.add(new ArrayList<>(path));
            count++;
            return;
        }
        // 计算当前行所有可以放置皇后的位置
        int availablePositions = ((1 << n) - 1) & (~(col | diag1 | diag2));
        while (availablePositions != 0) {
            // 取出最右边的 1
            int position = availablePositions & (-availablePositions);
            // 计算该位置对应的列索引
            int colIndex = Integer.bitCount(position - 1);
            // 生成当前行的字符串表示
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                sb.append(i == colIndex ? 'Q' : '.');
            }
            path.add(sb.toString());
            // 递归处理下一行
            dfs(row + 1, col | position, (diag1 | position) << 1, (diag2 | position) >> 1, path);
            // 回溯
            path.remove(path.size() - 1);
            // 移除最右边的 1
            availablePositions &= (availablePositions - 1);
        }
    }

    public static void main(String[] args) {
        NQueens solver = new NQueens();
        int n = 4;
        List<List<String>> solutions = solver.solveNQueens(n);
        for (List<String> solution : solutions) {
            for (String row : solution) {
                System.out.println(row);
            }
            System.out.println();
        }
    }
}