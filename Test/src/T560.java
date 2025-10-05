import java.util.Arrays;
import java.util.HashMap;

public class T560 {
    public static void main(String[] args) {
        int[] nums = {2,-1,-1,1};
        int k = 1;
        System.out.println(new T560().subarraySum(nums, k));
        System.out.println(subarraySum1(nums,k));

    }
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == k) {
                count++;
            }
            int sum = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                sum += nums[j];
                if (sum == k) {
                    count++;
                }
            }
        }
        return count;
    }
    public static int subarraySum1(int[] nums, int k) {
        //建立hashmap
        HashMap<Integer,Integer> map = new HashMap<>();
        int count = 0;
        int preSum = 0;
        map.put(0,1);
        for (int num : nums) {
            preSum = preSum + num;
            if (map.containsKey(preSum - k)) {
                count += map.get(preSum - k);
            }
            map.put(preSum, map.getOrDefault(preSum, 0) + 1);
        }
        return count;
    }
}
