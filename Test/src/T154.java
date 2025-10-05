public class T154 {
    public static void main(String[] args) {
        T154 t = new T154();
        int[] nums = {3, 1, 3};
        System.out.println(t.findMin(nums));
    }
    public int findMin(int[] nums) {
        //循环不变量left - 1一定小于最小值下标
        //right + 1一定大于等于最小值下标
        int left = 0, right = nums.length - 2;
        int compare = nums[nums.length - 1];
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > compare) {
                left = mid + 1; // 最小值在右侧
            } else if (nums[mid] < compare) {
                right = mid - 1;    // 最小值在左侧或mid
            } else {
                //当前元素一定不是最小值，排除
                right--;        // 无法判断，缩小右边界
            }
        }
        return nums[left];
    }
}
