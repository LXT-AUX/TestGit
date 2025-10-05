public class T416 {
    public static void main(String[] args) {
        int[] nums = {1,2,5};
        System.out.println(canPartition1(nums));
    }
    public static boolean canPartition(int[] nums) {
        //先求和转换问题
        int sum = 0;
        for(int i : nums){
            sum += i;
        }
        if(sum % 2 != 0){
            return false;
        }
        //转换为从数组中选取自己和为sum的一半
        int target = sum / 2;
        //dp数组表示数组前i个元素是否可以组成和为j
        Boolean[][] dp = new Boolean[nums.length + 1][target + 1];
        //初始化dp数组
        for(int i = 0; i <= nums.length; i++){
            dp[i][0] = true;
        }
        for (int i = 1; i <= target; i++){
            dp[0][i] = false;
        }
        for(int i = 1; i <= nums.length; i++){
            for (int j = 1; j <= target; j++){
                if(nums[i - 1] > j){
                    //如果数组当前值大于j，则不能选取
                    dp[i][j] = dp[i - 1][j];
                }else {
                    //如果数组当前值小于等于j，则可以选择选取或不选取,两种条件取或
                    dp[i][j] = dp[i-1][j] || dp[i-1][j-nums[i-1]];
                }
            }
        }
        return dp[nums.length][target];
    }
    public static boolean canPartition1(int[] nums) {
        //先求和转换问题
        int sum = 0;
        for(int i : nums){
            sum += i;
        }
        if(sum % 2 != 0){
            return false;
        }
        //转换为从数组中选取自己和为sum的一半
        int target = sum / 2;
        //定义dp数组含义为容量为target的背包，最多可以装多少
        int[] dp = new int[target + 1];
        for(int i = 0; i < nums.length; i++){
            //正序遍历会导致重复计算，倒序遍历可以避免重复计算
            //如果j小于nums[i],则不能选取，dp[j] = dp[j]
           for (int j = target; j >= nums[i]; j--){
               //如果正序遍历，之前一旦把物体放入，加上nums[i],后面每一次循环都会在这个基础上再加上nums[i],到最后一个就加了很多次了,所以需要倒序遍历
               dp[j] = Math.max(dp[j], dp[j - nums[i]] + nums[i]);
           }
        }
        return dp[target] == target;
    }
}
