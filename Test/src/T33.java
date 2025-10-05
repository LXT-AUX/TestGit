public class T33 {
    public static void main(String[] args) {
        int[] nums = {4,5,6,7,8,1,2,3};
        int target = 8;
        System.out.println(search(nums,target));
    }
    //左闭右闭写法
    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + right >> 1;
            if (nums[mid] == target) return mid;
            // 如果左边为有序区间
            if (nums[left] <= nums[mid]) {
                //如果target在左区间，则在左区间二分
                //如果target在右区间(乱序区间)，则使left=mid+1，则能转移到右区间
                if (target >= nums[left] && target < nums[mid]) right = mid - 1;
                else left = mid + 1;
            }
            // 如果右边为有序区间
            else {
                if (target > nums[mid] && target <= nums[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        return -1;
    }
}
