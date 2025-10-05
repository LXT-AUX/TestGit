import java.util.HashMap;

public class T189 {
    public static void main(String[] args) {

    }
    public static void rotate(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(i, nums[i]);
        }
        for (int i = 0; i < nums.length; i++) {
            nums[(i + k) % nums.length] = map.get(i);
        }
    }
    public static void rotate1(int[] nums, int k) {
        k = k % nums.length;
        //对numsreverse
        reverse(nums, 0, nums.length - 1);
        //对前k个reverse
        reverse(nums, 0, k - 1);
        //对后面reverse
        reverse(nums, k, nums.length - 1);

    }
    public static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            T283.swap(nums, start, end);
            start++;
            end--;
        }
    }
}
