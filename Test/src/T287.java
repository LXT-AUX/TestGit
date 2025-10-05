public class T287 {
    public static void main(String[] args) {
        int[] nums = {1,2,2,2,4,5};
        System.out.println(findDuplicate2(nums));

    }
    public static int findDuplicate(int[] nums) {
        int p = 0;
        while ( p < nums.length ) {
            while ( p + 1 != nums[p] && nums[p] != nums[nums[p] - 1] ) {
                int temp = nums[p];
                nums[p] = nums[nums[p] - 1];
                nums[temp - 1] = temp;
            }
            if (nums[p] == nums[nums[p] - 1] && p != nums[p] - 1) {
                return nums[p];
            }
            p++;
        }
        return -1;
    }
    //将数组看成链表，数字表示我要去的索引，如果有重复元素一定会有环
    public static int findDuplicate1(int[] nums) {
        int slow = nums[0], fast = nums[nums[0]];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[nums[fast]];
        }
        slow = 0;
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
    //二分法
    public static int findDuplicate2(int[] nums) {
        int left = 1, right = nums.length - 1;
        int res = -1;
        while (left <= right) {
            int mid = (left + right) >> 1;
            int cnt = 0;
            for (int num : nums) {
                if (num <= mid) {
                    cnt++;
                }
            }
            //如果cnt > mid,代表target在mid左边，mid本身也可能是答案
            if (cnt > mid) {
                right = mid - 1;
                res = mid;
            }else {
                left = mid + 1;
            }
        }
        return res;
    }
    //符号标志法
    public static int findDuplicate3(int[] nums) {
        for (int num : nums) {
            int index = Math.abs(num) - 1;
            if (nums[index] < 0) {
                return index + 1;
            }else {
                nums[index] = -nums[index];
            }
        }
        return -1;
    }
}
