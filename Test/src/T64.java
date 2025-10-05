public class T64 {
    public static void main(String[] args) {
        int[][] grid = {{1,3,1},{1,5,1},{4,2,1}};
        System.out.println(minPathSum(grid));
    }
    public static int minPathSum(int[][] grid) {
        //dp[i][j]表示到位置i+1，j+1时的最小路径开销
        int[][] dp = new int[grid.length][grid[0].length];
        //初始化dp第一行和第一列
        dp[0][0] = grid[0][0];
        //状态转移方程，dp[i][j] = min(dp[i-1][j], dp[i][j-1]) + grid[i][j]
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(i == 0 && j == 0) continue;
                if (i == 0){
                    dp[i][j] = dp[i][j-1] + grid[i][j];
                }else if(j == 0){
                    dp[i][j] = dp[i-1][j] + grid[i][j];
                }else {
                    dp[i][j] = Math.min(dp[i-1][j], dp[i][j-1]) + grid[i][j];
                }
            }
        }
        return dp[grid.length-1][grid[0].length-1];
    }
}
