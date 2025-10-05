import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class T442 {
    public static void main(String[] args) {
        int[] nums = {4,3,2,2,8,2,3,7};
        List<Integer> ans = findDuplicates(nums);
        System.out.println(ans);
    }
    public static List<Integer> findDuplicates(int[] nums) {
        int n = nums.length;
        //创建一个数组去重
        int[] arr = new int[n];
        List<Integer> ans = new ArrayList<Integer>();
        //第一层保证遍历所有元素
        for (int i = 0; i < n; ++i) {
            /*
            第二层使用while循环调整元素到正确为止
            如果nums[i] != i+1，则将nums[i]放到正确的位置，下表为本身的值减去1
             */
            while (nums[i] != i + 1) {
                //判断数据要移动道德为止是否等于本身
                //如果相等，则说明重复
                if (nums[i] == nums[nums[i] - 1]) {
                    //如果arr[nums[i] - 1] == 0，则说明第一次添加
                    if (arr[nums[i] - 1] == 0) {
                        ans.add(nums[i]);
                        arr[nums[i] - 1] = 1;
                    }
                    break;
                }
                //交换数据
                int temp = nums[i];
                nums[i] = nums[nums[i] - 1];
                nums[temp - 1] = temp;
            }
        }
        //set转为list
        return ans;
    }
    public static List<Integer> findDuplicates1(int[] nums) {
        List<Integer> ans = new ArrayList<Integer>();
        for (int i = 0; i < nums.length; ++i) {
            //用对应位置的正负标记数据是否出现
            int target_index = Math.abs(nums[i]) - 1;
            if (nums[target_index] < 0) {
                ans.add(Math.abs(nums[i]));
            }else {
                nums[target_index] = -nums[target_index];
            }
        }
        return ans;
    }
}
