public class T209 {
    public int minSubArrayLen(int target, int[] nums) {
        //默认ans给一个大于所有可能情况的值
        int ans = nums.length + 1;
        int sum = 0;
        int left = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            //如果和减去nums[left]都大于等于target，则收缩left
            while (sum - nums[left] >= target) {
                sum = sum - nums[left];
                left++;
            }
            //如果sum大于等于target，则更新ans。此时left已经收缩到最短
            if (sum >= target){
                ans = Math.min(ans,i - left + 1);
            }
        }
        return ans <= nums.length ? ans:0;
    }
}
