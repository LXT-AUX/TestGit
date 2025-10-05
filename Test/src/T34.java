public class T34 {
    public static void main(String[] args) {
        int[] nums = {5,7,7,7,7,7,8,8,8,8,8,8,8,10};
        int target = 8;
        System.out.println(binarySearchFirst(nums, target));
    }
    public static int[] searchRange(int[] nums, int target) {
        int[] res = new int[2];
        res[0] = binarySearch(nums, target, 0, nums.length - 1);
        if (res[0] == -1) {
            res[1] = -1;
            return res;
        }
        int left = res[0], right = res[0];
        while (left > 0 && nums[left - 1] == target) {
            left--;
        }
        while (right < nums.length - 1 && nums[right + 1] == target) {
            right++;
        }
        res[0] = left;
        res[1] = right;
        return res;
    }
    //二分查找
    public static int binarySearch(int[] nums, int target, int left, int right) {
        if (left > right) {
            return -1;
        }
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }else if (nums[mid] < target) {
                left = mid + 1;
            }else {
                right = mid - 1;
            }
        }
        return -1;
    }
    //二分查找搜索traget第一个出现的位置
    public static int binarySearchFirst(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                right = mid;
            }else if (nums[mid] < target) {
                left = mid + 1;
            }else if (nums[mid] > target) {
                right = mid - 1;
            }
        }
        if (nums[left] == target) {
            return left;
        }
        return -1;
    }
}
