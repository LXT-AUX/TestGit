public class T35 {
    public static void main(String[] args) {
        int[] nums = {1,3,5,7};
        int target = 6;
        System.out.println(searchInsert(nums,target));
    }
    public static int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while(left <= right) {
            int mid = (left + right) / 2;
            if (target < nums[mid]) {
                right = mid - 1;
            }else if (target > nums[mid]) {
                left = mid + 1;
            }else {
                return mid;
            }
        }
        //如果没找到，left会大于right，此时left的位置就是应该插入的位置，我们的target大于left对应的数字
        return left;
    }
}
