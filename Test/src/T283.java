import java.awt.image.LookupOp;
import java.util.Arrays;

public class T283 {
    public static void main(String[] args) {
        int[] nums = {1, 0};
    }

    public static int[] moveZeroes1(int[] nums) {
        int p1 = 0;//寻找非零元素
        int p2 = 0;//标记非0元素个数
        for (int i = 0; i < nums.length; ++i) {
            if (nums[i] != 0) {
                nums[p2++] = nums[i];
            }
        }
        while (p2 < nums.length) {
            nums[p2++] = 0;
        }
        return nums;
    }

    public static void moveZeroes2(int[] nums) {
        int n = nums.length, left = 0, right = 0;
        while (right < n) {
            if (nums[right] != 0) {
                swap(nums, left, right);
                left++;
            }
            right++;
        }
    }

    public static void swap(int[] nums, int left, int right) {
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;
    }
}
