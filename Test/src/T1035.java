public class T1035 {
    public static void main(String[] args) {
        T1035 t = new T1035();
        int[] nums1 = {2,5,1,2,5};
        int[] nums2 = {10,5,2,1,5,2};
        System.out.println(t.maxUncrossedLines(nums1,nums2));
    }
    public int maxUncrossedLines(int[] nums1, int[] nums2) {
        //二维dp，设dp[i][j]为以第i，j个数所能绘制的最大连线数
        int[][] dp = new int[nums1.length + 1][nums2.length + 1];
        for (int i = 1; i <= nums1.length; i++) {
            int count = 0;
            for (int j = 1; j <= nums2.length; j++) {
                if (nums1[i - 1] == nums2[j - 1] && count == 0) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    count++;
                }else if (nums1[i - 1] == nums2[j - 1] && count != 0){
                    dp[i][j] = Math.max(dp[i - 1][j - 1] + 1, dp[i - 1][j]);
                    count++;
                }else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[nums1.length][nums2.length];
    }
}
