public class T152 {
    public static void main(String[] args) {
        int[] nums = {2,3,-2,4,-4,-15};
        System.out.println(maxProduct(nums));
    }
    public static int maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;
        int currentMax = 1;//以当前节点为终结节点的连续的最大连续子序列乘积
        int currentMin = 1;//以当前节点为终结节点的连续的最小连续子序列乘积
        for(int i = 0; i < nums.length; i++) {
            //如果当前数据为负数
            if (nums[i] < 0) {
                int temp = currentMax;
                currentMax = currentMin;
                currentMin = temp;
            }
            currentMax = Math.max(currentMax * nums[i], nums[i]);
            currentMin = Math.min(currentMin * nums[i], nums[i]);
            max = Math.max(max,currentMax);
        }
        return max;
    }
}
