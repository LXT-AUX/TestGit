public class T376 {
    public static void main(String[] args) {
        int[] nums = {5, 17, 10, 13, 10, 16, 8};
        int res = wiggleMaxLength(nums);
        System.out.println(res);
    }
    //能变向就赶快变向，晚点变向后再寻找下一次最近的变向会包含在第一次的结果中，
    //反而还会错过中间的一些结果
    public static int wiggleMaxLength(int[] nums) {
        if (nums.length < 2 ) {
            return nums.length;
        }
        int preDiff = 0;
        int curDiff;
        int res = 1;
        for (int i = 1; i < nums.length; i++) {
            curDiff = nums[i] - nums[i - 1];
            if ((preDiff <= 0 && curDiff > 0) || (preDiff >= 0 && curDiff < 0)) {
                res++;
                //此时更新preDiff
                preDiff = curDiff;
            }
        }
        return res;
    }
}
