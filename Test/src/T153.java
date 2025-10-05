public class T153 {
    public static void main(String[] args) {
        int[] nums = {2,3,4,5,6,7,1};
        System.out.println(findMin(nums));
    }
    //左闭右闭写法
    public static int findMin(int[] nums) {
        //取最后一个数作为比较值
        int compare = nums[nums.length - 1];
        int l = 0;int r = nums.length - 2;
        while (l <= r) {
            int mid = (l + r) >> 1;
            System.out.println(mid);
            if (nums[mid] > compare) {
                //说明旋转点在mid的右边
                l = mid + 1;
            }else if (nums[mid] < compare) {
                //说明旋转点在mid的左边
                r = mid - 1;
            }
        }
        return nums[l];
    }
    //左闭右开写法
    public static int findMin2(int[] nums) {
        int compare = nums[nums.length - 1];
        int l = 0;int r = nums.length - 1;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums[mid] > compare) {
                l = mid + 1;
            }else if (nums[mid] < compare) {
                r = mid;
            }
        }
        return nums[l];
    }
    //左开右开
    public static int findMin3(int[] nums) {
        int compare = nums[nums.length - 1];
        int l = -1;int r = nums.length;
        while (l + 1 < r) {
            int mid = (l + r) >> 1;
            if (nums[mid] > compare) {
                l = mid;
            }else if (nums[mid] < compare) {
                r = mid;
            }
        }
        return nums[r];
    }
}
