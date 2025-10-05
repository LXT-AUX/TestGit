import java.util.LinkedList;
import java.util.Queue;

public class T994 {
    public static void main(String[] args) {
         //生成一个这样的grid[[2,1,1],[1,1,0],[0,1,1]]
        int[][] grid = {{0,2}};
        System.out.println(orangesRotting(grid));
    }
    public static int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        //记录腐烂的橘子
        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});
                }
            }
        }
        int res = bfs(grid, queue);
        //判断是否还有好橘子
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    return -1;
                }
            }
        }
        return res;
    }
    public static int bfs(int[][] grid, Queue<int[]> queue) {
        if (queue.isEmpty()) {
            return 0;
        }
        //记录时间
        int count = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                //此时取出烂橘子
                int[] point = queue.poll();
                int x = point[0];
                int y = point[1];
                //判断上下左右是否有好橘子
                //判断上
                if (x - 1 >= 0 && grid[x - 1][y] == 1) {
                    grid[x - 1][y] = 2;
                    queue.offer(new int[]{x - 1, y});
                }
                if (x + 1 < grid.length && grid[x + 1][y] == 1) {
                    //判断下
                    grid[x + 1][y] = 2;
                    queue.offer(new int[]{x + 1, y});
                }
                if (y - 1 >= 0 && grid[x][y - 1] == 1) {
                    //判断左
                    grid[x][y - 1] = 2;
                    queue.offer(new int[]{x, y - 1});
                }
                if (y + 1 < grid[0].length && grid[x][y + 1] == 1) {
                    //判断右
                    grid[x][y + 1] = 2;
                    queue.offer(new int[]{x, y + 1});
                }

            }
            count++;
        }
        return --count;
    }
}
