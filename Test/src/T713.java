public class T713 {
    public static void main(String[] args) {
        int[] nums = {1,2,3};
        int k = 0;
        System.out.println(numSubarrayProductLessThanK(nums,k));
    }
    public static int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k <= 1) return 0;
        int left = 0;
        int multiple = 1;
        int res = 0;
        for(int i = 0;i < nums.length; i++) {
            multiple = multiple * nums[i];
            while (multiple >= k) {
                multiple = multiple / nums[left];
                left++;
            }
            //只要代码执行到这就说明l - r的multiple < k,属于满足条件的集合,共有r - l + 1个
            res = res + i - left + 1;
        }
        return res;
    }
}
