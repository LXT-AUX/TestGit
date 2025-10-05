import java.util.PriorityQueue;

public class T215 {
    public static void main(String[] args) {
        int[] nums = {7,6,5,4,3,2,1};
        int k = 2;

        System.out.println(findKthLargest1(nums, k));
    }

    public static int findKthLargest(int[] nums, int k) {
        //生成一个堆，小的在堆顶，大的在堆底
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int num : nums) {
            pq.offer(num);
            //维护这个堆的size为k，如果比k大就会将比较小的值出堆
            if (pq.size() > k) {
                pq.poll();
            }
        }
        //此时堆顶就是第k大的元素
        return pq.poll(); // 取出第k个最小的元素
    }

    public static int findKthLargest1(int[] nums, int k) {
        return quickSort(nums, 0, nums.length - 1, k);
    }

    public static int quickSort(int[] nums, int left, int right, int k) {
        if (left >= right) {
            return -1;
        }
        //设定基准数
        int pivot = nums[left];
        int start = left;
        int end = right;
        //计算长度
        int len = nums.length;
        while (left < right) {
            while (left < right && nums[right] > pivot) {
                right--;
            }
            while (left < right && nums[left] <= pivot) {
                left++;
            }
            //如果二者不相等交换left和right
            if (left < right) {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
            }
        }
        //将基准数放到正确的位置，交换left和pivot
        int temp = nums[left];
        nums[left] = pivot;
        nums[start] = temp;
        if (left == len - k) {
            return nums[left];
        }else if (left > len - k) {
            return quickSort(nums, start, left - 1, k );
        }else {
            //如果第k大的数在基准数右边，则减去比他小的这一部分还是第k大的数
            return quickSort(nums, left + 1, end, k);
        }
    }
}

