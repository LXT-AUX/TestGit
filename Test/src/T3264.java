import java.util.Arrays;

public class T3264 {
    public static int[] getFinalState(int[] nums, int k, int multiplier) {
        for (int i = 0; i < k; i++) {
            int index = findMin(nums);
            nums[index] = nums[index] * multiplier;
        }
        return nums;
    }
    public static int findMin(int[] nums) {
        int n = nums.length - 1;
        int min = nums[0];
        int minIndex = 0;
        for (int i = 0; i < n; i++) {
            if (min > nums[i + 1]) {
                min = nums[i + 1];
                minIndex = i + 1;
            }
        }
        return minIndex;
    }
    public static void main(String[] args) {
        int[] nums = {2,1,3,5,6};
        int k = 5;
        int multiplier = 2;
        int[] result = getFinalState(nums, k, multiplier);
        System.out.println(Arrays.toString(result));
    }
}
