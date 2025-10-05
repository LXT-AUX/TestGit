import java.util.Arrays;

public class T743 {
    public static void main(String[] args) {
        int[][] times = {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}};
        int n = 4;
        int k = 2;
        System.out.println(new T743().networkDelayTime(times, n, k));

    }

    public int networkDelayTime(int[][] times, int n, int k) {
        final int INF = Integer.MAX_VALUE / 2;
        int[][] g = new int[n][n];
        //初始化距离矩阵
        for (int i = 0; i < n; i++) {
            Arrays.fill(g[i], INF);
        }
        //为距离矩阵赋值。-1代表对应点的下标
        for (int[] time : times) {
            g[time[0] - 1][time[1] - 1] = time[2];
        }
        //建立dist表示k到其他点的距离
        int[] dist = new int[n];
        Arrays.fill(dist, INF);
        //k到自己的距离为1
        dist[k - 1] = 0;
        //建立visited表示是否访问过表示终点集
        boolean[] visited = new boolean[n];
        //以下是迪杰斯特拉核心算法
        //遍历n次
        for (int i = 0; i < n; i++) {
            int x = -1;
            //找到距离k最近的点，第一次加入的点只要没访问过就可以
            for (int y = 0; y < n; y++) {
                if (!visited[y] && (x == -1 || dist[y] < dist[x])) {
                    x = y;
                }
            }
            visited[x] = true;
            //根据x点更新dist
            for (int y = 0; y < n; y++) {
                dist[y] = Math.min(dist[y], dist[x] + g[x][y]);
            }
        }
        //找到dist数组中最大值
        int ans = Arrays.stream(dist).max().getAsInt();
        return ans == INF ? -1 : ans ;
    }
}
