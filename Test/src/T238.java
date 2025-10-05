public class T238 {
    public static void main(String[] args) {
        int[] nums = {2, 2, 3, 4};
        int[] res = productExceptSelf(nums);

    }

    public static int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length];
        //前缀乘积
        int[] left = new int[nums.length];
        //后缀乘积
        int[] right = new int[nums.length];
        left[0] = 1;
        right[nums.length - 1] = 1;
        for (int i = 1; i < nums.length; i++) {
            left[i] = left[i - 1] * nums[i - 1];
        }
        for (int i = nums.length - 2; i >= 0; i--) {
            right[i] = right[i + 1] * nums[i + 1];
        }
        for (int i = 0; i < nums.length; i++) {
            ans[i] = left[i] * right[i];
        }
        return ans;
    }
}
