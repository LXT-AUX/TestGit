public class T63 {
    public static void main(String[] args) {
        T63 t = new T63();
        int[][] obstacleGrid = {{0,1},{0,0}};
        System.out.println(t.uniquePathsWithObstacles(obstacleGrid));
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        if(obstacleGrid[0][0] == 1 || obstacleGrid[obstacleGrid.length - 1][obstacleGrid[0].length - 1] == 1) {
            return 0;
        }
        //设dp[i][j]是到达地i行第j列的路径数
        int[][] dp = new int[obstacleGrid.length][obstacleGrid[0].length];
        //dp[i][j] = dp[i - 1][j] + dp[i][j - 1]
        //初始化
        int k = 0, n = 1;
        while ( k < obstacleGrid[0].length && obstacleGrid[0][k] != 1) {
            dp[0][k] = 1;
            k++;
        }
        while (n < obstacleGrid.length && obstacleGrid[n][0] != 1) {
            dp[n][0] = 1;
            n++;
        }
        for (int i = 1; i < obstacleGrid.length; i++) {
            for (int j = 1; j < obstacleGrid[0].length; j++) {
                if (obstacleGrid[i][j] != 1) {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }else {
                    dp[i][j] = 0;
                }
            }
        }
        return dp[obstacleGrid.length - 1][obstacleGrid[0].length - 1];
    }}
