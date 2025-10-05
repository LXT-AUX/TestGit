import java.util.HashSet;

public class T41 {
    public static void main(String[] args) {
        int[] nums = {0,1,2,2,2,3,4};
        System.out.println(new T41().firstMissingPositive1(nums));

    }

    public int firstMissingPositive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        //因为只考虑正数，所以直接从i开始，如果数组中包含多个负数，到不了nums.length就会return
        //如果有一个负数，刚好在nums.lengthreturn
        for (int i = 1; i <= nums.length; i++) {
            if (!set.contains(i))
                return i;
        }
        //纯正数情况，所有i都包含，返回length+1
        return nums.length + 1;
    }
    //置换，没找到一个元素就将其恢复到对应位置
    public int firstMissingPositive1(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int temp = nums[nums[i] - 1];
                nums[nums[i] - 1] = nums[i];
                nums[i] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1)
                return i + 1;
        }
        return n + 1;
    }
    public static int firstMissingPositive2(int[] nums) {
        int n = nums.length;
        //对于小于0或者大于n的数，不希望他们影响结果，通通设置为n+1
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = n + 1;
            }
        }
        //将每个数对应的位置设置为负数，比如把nums[0]的位置设置为负数，2把nums[1]的位置设置为负数
        for (int i = 0; i < n; i++) {
            int num = Math.abs(nums[i]);
            //只处理小于等于n的数，因为长度为n的数组最多只能标记n个数
            if (num <= n)
                nums[num - 1] = -Math.abs(nums[num - 1]);
        }
        //遍历数组，第一个正数的位置就是缺失的数，如果有负数或者大于n的数，这一步一定会出结果
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0)
                return i + 1;
        }
        //如果数组中全是连续正数，那么缺失的就是n+1
        return n + 1;
    }
}
