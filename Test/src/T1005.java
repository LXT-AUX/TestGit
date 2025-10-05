import java.util.Arrays;
import java.util.PriorityQueue;

public class T1005 {
    public static void main(String[] args) {
        int[] nums = {5,6,9,-3,3};
        int k = 2;
        int res = largestSumAfterKNegations(nums, k);
        System.out.println(res);
    }
    public static int largestSumAfterKNegations(int[] nums, int k) {
        // 使用优先队列（最小堆）存储数组元素
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int num : nums) {
            pq.offer(num);
        }

        // 进行 k 次取反操作
        while (k > 0) {
            int min = pq.poll();
            pq.offer(-min);
            k--;
            //当堆中最小值为正数时
            if (pq.peek() >= 0) {
                if( k % 2 == 1) {
                    pq.offer(-pq.poll());
                }
                break;
            }
        }

        // 计算操作后数组元素的总和
        int res = 0;
        while (!pq.isEmpty()) {
            res += pq.poll();
        }
        return res;
    }
    public int largestSumAfterKNegations1(int[] nums, int k) {
        // 排序，把可能有的负数排到前面
        Arrays.sort(nums);
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            // 贪心：如果是负数，而k还有盈余，就把负数反过来
            if (nums[i] < 0 && k > 0) {
                nums[i] = -1 * nums[i];
                k--;
            }
            sum += nums[i];
        }
        //k为0或者k为偶数，sum就是答案
        if (k % 2 == 0) {
            return sum;
        }
        //k为奇数，sum减去两倍的最小值
        Arrays.sort(nums);
        return sum -  2 * nums[0];
    }
}
